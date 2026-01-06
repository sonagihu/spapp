# API 테스트 스크립트

Write-Host "=== 1단계: 애플리케이션 상태 확인 ===" -ForegroundColor Green
try {
    $response = Invoke-WebRequest -Uri "http://localhost:8080/api/test/tables" -UseBasicParsing -TimeoutSec 5
    Write-Host "애플리케이션 실행 중!" -ForegroundColor Green
    Write-Host "테이블 목록: $($response.Content)"
} catch {
    Write-Host "애플리케이션이 실행되지 않았거나 오류가 있습니다: $($_.Exception.Message)" -ForegroundColor Red
    exit
}

Write-Host "`n=== 2단계: 테이블 구조 확인 ===" -ForegroundColor Green
try {
    $dept = Invoke-WebRequest -Uri "http://localhost:8080/api/test/dept-structure" -UseBasicParsing
    Write-Host "dept 테이블 구조: $($dept.Content)"
    
    $emp = Invoke-WebRequest -Uri "http://localhost:8080/api/test/emp-structure" -UseBasicParsing
    Write-Host "emp 테이블 구조: $($emp.Content)"
} catch {
    Write-Host "테이블 구조 확인 실패: $($_.Exception.Message)" -ForegroundColor Red
}

Write-Host "`n=== 3단계: 부서 추가 테스트 ===" -ForegroundColor Green
$json = '{"deptno":"01","deptnm":"DevTeam"}'
$bytes = [System.Text.Encoding]::UTF8.GetBytes($json)
try {
    $response = Invoke-WebRequest -Uri "http://localhost:8080/api/dept" -Method POST -ContentType "application/json; charset=utf-8" -Body $bytes -UseBasicParsing
    Write-Host "성공! Status: $($response.StatusCode)" -ForegroundColor Green
    Write-Host "응답: $($response.Content)"
} catch {
    $statusCode = $_.Exception.Response.StatusCode.value__
    Write-Host "실패! Status: $statusCode" -ForegroundColor Red
    
    $reader = New-Object System.IO.StreamReader($_.Exception.Response.GetResponseStream())
    $body = $reader.ReadToEnd()
    Write-Host "응답 본문: $body" -ForegroundColor Yellow
    
    if ($statusCode -eq 400) {
        Write-Host "`n400 에러는 보통 JSON 파싱 문제입니다." -ForegroundColor Yellow
        Write-Host "요청 본문을 확인하세요: $json"
    } elseif ($statusCode -eq 500) {
        Write-Host "`n500 에러는 서버 내부 오류입니다." -ForegroundColor Yellow
        Write-Host "애플리케이션 로그를 확인하세요."
    }
}

Write-Host "`n=== 4단계: 모든 부서 조회 ===" -ForegroundColor Green
try {
    $response = Invoke-WebRequest -Uri "http://localhost:8080/api/dept" -UseBasicParsing
    Write-Host "부서 목록: $($response.Content)"
} catch {
    Write-Host "조회 실패: $($_.Exception.Message)" -ForegroundColor Red
}

