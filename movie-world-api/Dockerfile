# =============================================================================
# Single-stage build and runtime (no multi-stage)
# =============================================================================
FROM maven:3.9-eclipse-temurin-17
WORKDIR /app

# Copy POM and download dependencies (cached unless pom.xml changes)
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copy source and build (skip tests for faster image build; run tests in CI)
COPY src ./src
RUN mvn clean package -DskipTests -B

# Single JAR with fixed name for ENTRYPOINT
RUN cp /app/target/movie-world-api-*.jar /app/app.jar

# Run as non-root user (Debian-based image)
RUN groupadd -r appgroup && useradd -r -g appgroup -d /app appuser \
    && chown -R appuser:appgroup /app
USER appuser

# Default: run with "local" profile (HSQLDB + data.sql) so container starts without MySQL.
# Override with -e SPRING_PROFILES_ACTIVE=default and set MYSQL_HOST etc. for MySQL.
ENV SPRING_PROFILES_ACTIVE=local

# Application listens on 8080 (see application.properties: server.port=8080)
EXPOSE 8080

# Exec form: proper signal handling (SIGTERM)
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
