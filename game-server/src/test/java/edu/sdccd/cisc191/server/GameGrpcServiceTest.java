package edu.sdccd.cisc191.server;

import edu.sdccd.cisc191.grpc.JoinMatchRequest;
import edu.sdccd.cisc191.grpc.JoinMatchResponse;
import edu.sdccd.cisc191.grpc.MatchResultResponse;
import edu.sdccd.cisc191.grpc.PlayMatchRequest;
import edu.sdccd.cisc191.server.grpc.GameGrpcService;
import io.grpc.stub.StreamObserver;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GameGrpcServiceTest {

    @Test
    void joinMatchReturnsMatchDetails() {
        GameGrpcService service = new GameGrpcService();
        TestObserver<JoinMatchResponse> observer = new TestObserver<>();

        service.joinMatch(
                JoinMatchRequest.newBuilder()
                        .setPlayerName("Ada")
                        .setDifficulty("Hard")
                        .setRanked(true)
                        .build(),
                observer
        );

        assertNotNull(observer.value);
        assertTrue(observer.completed);
        assertEquals("Ada", observer.value.getPlayerName());
        assertEquals("Bot (Hard)", observer.value.getOpponentName());
        assertEquals("Hard", observer.value.getDifficulty());
        assertTrue(observer.value.getRanked());
    }

    @Test
    void playMatchReturnsWinner() {
        GameGrpcService service = new GameGrpcService();
        TestObserver<JoinMatchResponse> joinObserver = new TestObserver<>();

        service.joinMatch(
                JoinMatchRequest.newBuilder()
                        .setPlayerName("Ada")
                        .setDifficulty("Normal")
                        .build(),
                joinObserver
        );

        TestObserver<MatchResultResponse> playObserver = new TestObserver<>();

        service.playMatch(
                PlayMatchRequest.newBuilder()
                        .setMatchId(joinObserver.value.getMatchId())
                        .setPlayerName("Ada")
                        .build(),
                playObserver
        );

        assertNotNull(playObserver.value);
        assertTrue(playObserver.completed);
        assertFalse(playObserver.value.getWinnerName().isBlank());
        assertFalse(playObserver.value.getLoserName().isBlank());
        assertNotEquals(playObserver.value.getWinnerName(), playObserver.value.getLoserName());
    }

    private static class TestObserver<T> implements StreamObserver<T> {
        private T value;
        private boolean completed;

        @Override
        public void onNext(T value) {
            this.value = value;
        }

        @Override
        public void onError(Throwable throwable) {
            fail(throwable);
        }

        @Override
        public void onCompleted() {
            this.completed = true;
        }
    }
}
