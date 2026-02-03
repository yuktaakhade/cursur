# Docker Image Security Scan

This document describes how to scan the MovieWorld API Docker image for security vulnerabilities and lists known issues for the base images.

## Quick scan (when Docker is available)

From the `movie-world-api` directory:

```powershell
.\scan-docker-image.ps1
```

The script will:

1. Build the image `movie-world-api:scan`.
2. Run **Trivy** in a container and report **CRITICAL** and **HIGH** vulnerabilities in the image (base image + OS packages + application dependencies).

## Manual scan

1. **Build the image**
   ```powershell
   docker build -t movie-world-api:scan .
   ```

2. **Run Trivy** (no local Trivy install needed; runs inside Docker)
   ```powershell
   docker run --rm -v /var/run/docker.sock:/var/run/docker.sock -v trivy-cache:/root/.cache/ aquasec/trivy image movie-world-api:scan --severity CRITICAL,HIGH --format table
   ```

   To fail the build if any CRITICAL/HIGH are found (e.g. in CI):
   ```powershell
   docker run --rm -v /var/run/docker.sock:/var/run/docker.sock aquasec/trivy image movie-world-api:scan --severity CRITICAL,HIGH --exit-code 1
   ```

## Base images used

| Stage   | Image                           | Purpose        |
|--------|----------------------------------|----------------|
| Build  | `maven:3.9-eclipse-temurin-17`   | Compile & package |
| Runtime| `eclipse-temurin:17-jre-alpine`  | Run the JAR    |

## Known vulnerabilities (base / Eclipse Temurin 17)

Keep base images updated to reduce risk. Historically reported issues for Eclipse Temurin 17 / OpenJDK 17 on Alpine include:

| Severity | CVE / issue | Component   | Mitigation |
|----------|-------------|------------|------------|
| High     | CVE-2024-20932 (CVSS 7.5) | JDK        | Use Temurin 17.0.10+ (Jan 2024+) |
| High     | CVE-2024-20918 (CVSS 7.4) | JDK        | Use Temurin 17.0.10+ |
| High     | CVE-2024-21147 (CVSS 7.4) | Hotspot    | Use Temurin 17.0.12+ (Jul 2024+) |
| Medium   | CVE-2025-21502 (CVSS 4.8) | Hotspot    | Use OpenJDK 17.0.14+ / Temurin 17.0.14+ |
| Low      | CVE-2024-21217 (CVSS 3.7) | Serialization | Use Temurin 17.0.13+ (Nov 2024+) |

**Recommendation:** Pin to a recent Eclipse Temurin 17 JRE Alpine tag and rebuild periodically, for example:

- `eclipse-temurin:17.0.14_11-jre-alpine` or newer (check [Eclipse Temurin Docker Hub](https://hub.docker.com/_/eclipse-temurin) / [Adoptium](https://adoptium.net/) for the latest 17 LTS tags).

Update the **runtime** stage in `Dockerfile`:

```dockerfile
FROM eclipse-temurin:17.0.14_11-jre-alpine
```

Rebuild and re-run the Trivy scan after changing the base image.

## If Docker is not installed

1. Install **Docker Desktop** for Windows: https://docs.docker.com/desktop/install/windows-install/
2. Ensure Docker is running, then run `.\scan-docker-image.ps1` again.

Alternatively, use another scanner (e.g. **Snyk**, **Docker Scout** if using Docker Hub) against the same image name/tag after pushing to a registry.
