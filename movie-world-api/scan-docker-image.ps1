# =============================================================================
# Docker image security scan using Trivy (container scanner)
# Run this script from movie-world-api directory when Docker is installed.
# =============================================================================

$ErrorActionPreference = "Stop"
$ImageName = "movie-world-api:scan"

# Check Docker
if (-not (Get-Command docker -ErrorAction SilentlyContinue)) {
    Write-Host "Docker is not in PATH. Install Docker Desktop or add Docker to PATH, then run this script again." -ForegroundColor Yellow
    Write-Host "See: https://docs.docker.com/desktop/install/windows-install/" -ForegroundColor Cyan
    exit 1
}

Set-Location $PSScriptRoot

Write-Host "Building image: $ImageName ..." -ForegroundColor Cyan
docker build -t $ImageName .
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }

Write-Host "`nScanning image for CRITICAL and HIGH vulnerabilities (Trivy) ..." -ForegroundColor Cyan
docker run --rm `
    -v /var/run/docker.sock:/var/run/docker.sock `
    -v trivy-cache:/root/.cache/ `
    aquasec/trivy image $ImageName `
    --severity CRITICAL,HIGH `
    --exit-code 0 `
    --format table

$exit = $LASTEXITCODE
if ($exit -ne 0) {
    Write-Host "`nTrivy found issues (exit code $exit). Review output above." -ForegroundColor Yellow
} else {
    Write-Host "`nScan completed. Review any CRITICAL/HIGH findings above." -ForegroundColor Green
}
exit $exit
