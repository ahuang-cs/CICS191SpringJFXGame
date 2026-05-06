package edu.sdccd.cisc191.server.grpc;

public class ServerMatch {
    private final String matchId;
    private final String playerName;
    private final String opponentName;
    private final String difficulty;
    private final boolean ranked;
    private boolean complete;
    private String winnerName = "";

    public ServerMatch(
            String matchId,
            String playerName,
            String opponentName,
            String difficulty,
            boolean ranked
    ) {
        this.matchId = matchId;
        this.playerName = playerName;
        this.opponentName = opponentName;
        this.difficulty = difficulty;
        this.ranked = ranked;
    }

    public String getMatchId() {
        return matchId;
    }

    public String getPlayerName() {
        return playerName;
    }

    public String getOpponentName() {
        return opponentName;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public boolean isRanked() {
        return ranked;
    }

    public boolean isComplete() {
        return complete;
    }

    public String getWinnerName() {
        return winnerName;
    }

    public String getMatchType() {
        return ranked ? "ranked" : "casual";
    }

    public void completeWithWinner(String winnerName) {
        this.winnerName = winnerName;
        this.complete = true;
    }
}
