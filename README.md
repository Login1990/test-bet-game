# Test Bet Game API

This is a Java backend application built with Quarkus implementinmg a simple "red/black" betting game.
It provides endpoints for user authentification, placing bets and retriving leaderboard.

## WARNING

Several features are not production-grade and not secure for testing purposes - this is however fixable and is rectified in #Installation

Here is an incomplete list:
- Cryptologically insecure randomness
- Shared credentials
- Shared keys
- Arbitrary configuration

Private and public keys are shared in this repository, so should be remade if used for non-testing purposes, guide for what could be found [here](https://quarkus.io/guides/security-jwt#generating-a-jwt)

## Table of contents
- [Prerequisites](#prerequisites)
- [Installation](#installation)

## Prerequisites

- >= Java 21

- Docker and Docker Compose (recommended)
OR
- Local relational database 

- Maven (optional, recommended)

## Installation

### Clone repo

```bash
git clone https://github.com/Login1990/test-bet-game.git
cd test-bet-game
```

### Check configuration

The application comes preconfigured for convienience, but if you want to make changes navigate to 
```
/src/main/resources/application.properties 
```
where you can edit 

- DB credentials
- JWT life expectancy
etc. 

Here you also can disable preinserted DB values or change them at `import.sql`

### Start DB 

You can either manually start one or use preconfigured Dockerfile to set it up using Docker:

1. Go to `/src/main/docker`
2. Open CMD or Powershell (may need Admin priviledges, should be the same folder)
3. Run `docker compose up -d`

Database should be working now - credentials in `Dockerfile` are matching ones in `application.properties`

### Running the application in dev mode (JVM)

Either use local Maven installation 

```bash
mvn quarkus:dev
```
OR
```bash
./mvnw quarkus:dev
```
(has to be in a root directory)

### Running packaged

```bash
./mvnw package
java -jar target/quarkus-app/quarkus-run.jar
```

## Endpoints

### POST /login
Authenticate a user. Request body should include username and password.
On success returns a token (e.g., JWT) which should then be used in the Authorization: Bearer <token> header for other requests.
NB! The token is returned as a `body`, not as a cookie, so it requires manual extraction to use in /play endpoint.

### POST /play
Place a bet. Requires authentication - Authorization header should include the token from /login. Request body should include {"betOption: "BLACK"} or {"betOption: "RED"}.
Response indicates the outcome of the bet.

### GET /leaderboard
Retrieve the top‑players leaderboard. Optional parameters include Timeframe DAILY, MONTHLY, WEEKLY and ALL-TIME (default) and limit, which limits amount of players on leaderboard (default is 10).
