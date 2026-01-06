# Spring Boot 애플리케이션 종료 스크립트

$port = 8080
Write-Host "포트 $port 를 사용하는 프로세스를 찾는 중..." -ForegroundColor Yellow

$connections = Get-NetTCPConnection -LocalPort $port -ErrorAction SilentlyContinue

if ($connections) {
    $processIds = $connections | Select-Object -ExpandProperty OwningProcess -Unique
    foreach ($pid in $processIds) {
        $process = Get-Process -Id $pid -ErrorAction SilentlyContinue
        if ($process) {
            Write-Host "프로세스 종료 중: $($process.ProcessName) (PID: $pid, Path: $($process.Path))" -ForegroundColor Red
            Stop-Process -Id $pid -Force
            Write-Host "프로세스가 종료되었습니다." -ForegroundColor Green
        }
    }
    Write-Host "`n포트 $port 를 사용하는 모든 프로세스가 종료되었습니다." -ForegroundColor Green
} else {
    Write-Host "포트 $port 를 사용하는 프로세스가 없습니다." -ForegroundColor Yellow
}

