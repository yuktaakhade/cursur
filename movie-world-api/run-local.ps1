# Run MovieWorld API locally with embedded HSQLDB and static data (no MySQL, no H2)
$ErrorActionPreference = 'Stop'
$projectRoot = Split-Path -Parent $MyInvocation.MyCommand.Path
$jdk = "c:\Users\yuktaa\Desktop\cursur\.tools\jdk-17\jdk-17.0.17+10"

$env:JAVA_HOME = $jdk
$env:PATH = "$env:JAVA_HOME\bin;$env:PATH"

Write-Host "=== MovieWorld API - Local (HSQLDB + static data) ===" -ForegroundColor Cyan
Write-Host "Profile: local | DB: HSQLDB in-memory | Data: data.sql" -ForegroundColor Gray
Write-Host ""

Set-Location $projectRoot
& .\mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=local"
