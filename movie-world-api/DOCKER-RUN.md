# Running MovieWorld API in Docker

The application is configured to **run successfully inside the container** without any external database.

## Quick run (standalone, no MySQL)

```bash
# Build and run
docker build -t movie-world-api .
docker run -p 8080:8080 movie-world-api
```

Or with Docker Compose:

```bash
docker-compose up --build
```

Then open:
- **http://localhost:8080/** – Web UI (movies table)
- **http://localhost:8080/api/movies** – REST API

## How it works

- The Dockerfile sets **`SPRING_PROFILES_ACTIVE=local`** by default.
- With the `local` profile, the app uses **HSQLDB in-memory** and loads **data.sql** (15 movies).
- No MySQL or other services are required; the container starts and serves traffic.

## Run with MySQL

To use MySQL instead of HSQLDB:

1. In `docker-compose.yml`, uncomment the `mysql` service and the app’s `environment` and `depends_on` for MySQL.
2. Run:
   ```bash
   docker-compose up --build
   ```
3. Or run the app container with env overrides:
   ```bash
   docker run -p 8080:8080 \
     -e SPRING_PROFILES_ACTIVE=default \
     -e MYSQL_HOST=host.docker.internal \
     -e MYSQL_PORT=3306 \
     -e MYSQL_PASSWORD=rootpassword \
     movie-world-api
   ```
   (Ensure MySQL is reachable at `host.docker.internal:3306` or use the host IP.)

## Build stage note

The image is built with **Maven** (`maven:3.9-eclipse-temurin-17`) in the build stage and **Eclipse Temurin 17 JRE Alpine** in the runtime stage, so the app runs successfully inside the container with a small final image.
