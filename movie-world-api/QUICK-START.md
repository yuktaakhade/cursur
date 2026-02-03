# Quick Start Guide - Run MovieWorld API Locally

## Local run (no MySQL, no H2)

Use **HSQLDB** in-memory and **static data** from `data.sql`. No external database required.

### Prerequisites

- **Java 17** – use `.tools/jdk-17/` or set `JAVA_HOME`
- **Maven** – Maven Wrapper included (`mvnw.cmd`)

### Run the app

```powershell
cd c:\Users\yuktaa\Desktop\cursur\movie-world-api
.\run-local.ps1
```

Or manually:

```powershell
$env:JAVA_HOME="c:\Users\yuktaa\Desktop\cursur\.tools\jdk-17\jdk-17.0.17+10"
$env:PATH="$env:JAVA_HOME\bin;$env:PATH"
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=local"
```

### Verify

- App: **http://localhost:8080**
- API: **http://localhost:8080/api/movies** (returns 15 movies from `data.sql`)

```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/movies" -Method Get
```

## Default static data

`src/main/resources/data.sql` loads **15 movies** when using the `local` profile:

- The Matrix, Inception, The Dark Knight, Pulp Fiction, The Shawshank Redemption, Forrest Gump, The Godfather, Interstellar, The Lord of the Rings: The Return of the King, Fight Club, Goodfellas, The Silence of the Lambs, Saving Private Ryan, The Green Mile, The Prestige

## Profiles

| Profile | Database        | Use case                    |
|--------|------------------|-----------------------------|
| **local** | HSQLDB in-memory | Local run, no MySQL, `data.sql` |
| **default** | MySQL            | Production / Docker         |

## Run with MySQL (optional)

1. Start MySQL (e.g. `docker-compose up -d mysql`).
2. Run without the `local` profile:

   ```powershell
   .\mvnw.cmd spring-boot:run
   ```

## API endpoints

- `GET    /api/movies` – List all movies
- `GET    /api/movies/{id}` – Get movie by ID
- `POST   /api/movies` – Create a movie
- `PUT    /api/movies/{id}` – Update a movie
- `DELETE /api/movies/{id}` – Delete a movie

## Tests

Tests use **HSQLDB** (no H2, no MySQL):

```powershell
.\mvnw.cmd test
```

## Troubleshooting

### `JAVA_HOME` not set

```powershell
$env:JAVA_HOME="c:\Users\yuktaa\Desktop\cursur\.tools\jdk-17\jdk-17.0.17+10"
$env:PATH="$env:JAVA_HOME\bin;$env:PATH"
```

### Port 8080 in use

Set `server.port=8081` in `application.properties` or `application-local.properties`.
