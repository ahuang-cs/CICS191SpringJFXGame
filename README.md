# Spring Boot 3 + JavaFX FXML + gRPC 1v1 Match Lab

## Overview

This GitHub Classroom lab uses:

- **Spring Boot 3.5.14** for the game server
- **gRPC** for client/server communication
- **JavaFX + FXML** for the desktop client
- **JavaFX Task** so gRPC calls do not freeze the UI

This version does **not** use REST or JSON. It also does not use player roles or HP.

The server randomly chooses a winner when the client clicks **Play Match**.

---

## Modules

| Module | Purpose |
|---|---|
| `game-server` | Spring Boot 3 application that hosts the gRPC service |
| `game-client` | JavaFX/FXML desktop client that calls the gRPC server |

---

## Build

From the project root:

```bash
mvn clean install
```

This generates the Java gRPC classes from:

```text
game-server/src/main/proto/game_service.proto
game-client/src/main/proto/game_service.proto
```

Generated classes appear under each module's:

```text
target/generated-sources/protobuf
```

---

## Run the Spring Boot 3 gRPC Server

Open a terminal:

```bash
cd game-server
mvn spring-boot:run
```

Expected output:

```text
Spring Boot 3 gRPC Game Server started on port 50051
```

Leave this terminal running.

---

## Run the JavaFX Client

Open a second terminal:

```bash
cd game-client
mvn javafx:run
```

---

## How the App Works

| Step | What Happens |
|---|---|
| 1 | User enters a player name |
| 2 | User chooses difficulty |
| 3 | User chooses ranked or casual |
| 4 | User clicks **Join Match** |
| 5 | JavaFX controller starts a JavaFX `Task` |
| 6 | gRPC client sends `JoinMatchRequest` |
| 7 | Spring Boot 3 gRPC server creates a match |
| 8 | User clicks **Play Match** |
| 9 | gRPC client sends `PlayMatchRequest` |
| 10 | Server randomly chooses a winner |
| 11 | JavaFX client displays the winner |

---

## Important Design Choices

| Removed Feature | Replacement |
|---|---|
| REST | gRPC |
| JSON DTOs | Protobuf messages |
| Browser UI | JavaFX + FXML |
| Player roles | Difficulty only |
| HP tracking | Server returns winner and loser |
| Attack/Block/Heal | One **Play Match** action |

---

## Required TODOs

1. Verify the JavaFX FXML view is connected to the controller.
2. Keep UI logic in the controller and match state in `MatchViewModel`.
3. Keep gRPC calls inside JavaFX `Task` objects.
4. Add one small UI improvement.
5. Complete a Pull Request peer review.

---

## Reflection Questions

1. What does FXML define in this project?
2. What does the JavaFX controller do?
3. What belongs in `MatchViewModel` instead of the controller?
4. Why do gRPC calls run inside JavaFX `Task` objects?
5. What data is sent in `JoinMatchRequest`?
6. What data is returned in `MatchResultResponse`?
7. What role does Spring Boot 3 play on the server?
8. Why were REST and JSON removed?
9. What did your peer reviewer suggest?
10. What did you change after peer review?
