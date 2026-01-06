# Application status check and run script

$projectPath = Split-Path -Parent $MyInvocation.MyCommand.Path
Set-Location $projectPath

Write-Host "=== Step 1: Check existing processes ===" -ForegroundColor Cyan
$javaProcesses = Get-Process -Name java -ErrorAction SilentlyContinue
if ($javaProcesses) {
    Write-Host "Running Java processes:" -ForegroundColor Yellow
    $javaProcesses | Format-Table Id, ProcessName, StartTime -AutoSize
    
    Write-Host "`nStopping existing processes..." -ForegroundColor Yellow
    $port = 8080
    $connections = Get-NetTCPConnection -LocalPort $port -ErrorAction SilentlyContinue
    if ($connections) {
        $processIds = $connections | Select-Object -ExpandProperty OwningProcess -Unique
        foreach ($pid in $processIds) {
            Stop-Process -Id $pid -Force -ErrorAction SilentlyContinue
            Write-Host "Process $pid stopped" -ForegroundColor Green
        }
        Start-Sleep -Seconds 2
    }
} else {
    Write-Host "No running Java processes found." -ForegroundColor Green
}

Write-Host "`n=== Step 2: Check build ===" -ForegroundColor Cyan
if (Test-Path "build\libs\spapp-0.0.1-SNAPSHOT.jar") {
    Write-Host "JAR file exists." -ForegroundColor Green
} else {
    Write-Host "JAR file not found. Starting build..." -ForegroundColor Yellow
    .\gradlew.bat clean build -x test
    if ($LASTEXITCODE -ne 0) {
        Write-Host "Build failed!" -ForegroundColor Red
        exit 1
    }
    Write-Host "Build completed!" -ForegroundColor Green
}

Write-Host "`n=== Step 3: Start application ===" -ForegroundColor Cyan
Write-Host "Starting application. Check logs below..." -ForegroundColor Yellow
Write-Host "Press Ctrl+C to stop." -ForegroundColor Yellow
Write-Host ""

# Run in foreground (logs visible)
.\gradlew.bat bootRun
