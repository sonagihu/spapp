# Spring Boot 애플리케이션 시작 스크립트

$projectPath = Split-Path -Parent $MyInvocation.MyCommand.Path
Set-Location $projectPath

Write-Host "프로젝트 디렉토리: $projectPath" -ForegroundColor Cyan
Write-Host "애플리케이션을 시작합니다..." -ForegroundColor Yellow

# 기존 프로세스가 있으면 종료
$port = 8080
$connections = Get-NetTCPConnection -LocalPort $port -ErrorAction SilentlyContinue
if ($connections) {
    Write-Host "기존 프로세스를 종료합니다..." -ForegroundColor Yellow
    $processIds = $connections | Select-Object -ExpandProperty OwningProcess -Unique
    foreach ($pid in $processIds) {
        Stop-Process -Id $pid -Force -ErrorAction SilentlyContinue
    }
    Start-Sleep -Seconds 2
}

# Gradle로 애플리케이션 실행
Write-Host "Gradle bootRun 실행 중..." -ForegroundColor Green
.\gradlew.bat bootRun

