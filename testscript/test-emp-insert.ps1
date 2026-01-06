# Emp table insert 테스트 스크립트

Write-Host "=== Emp Table Insert ===" -ForegroundColor Cyan
Write-Host ""

# Insert할 데이터
$empData = @{
    id = "0001"
    name = "KJT"
    deptno = ""  # deptno는 선택사항 (필요시 값 설정)
} | ConvertTo-Json

Write-Host "Inserting data:" -ForegroundColor Yellow
Write-Host $empData
Write-Host ""

try {
    $bytes = [System.Text.Encoding]::UTF8.GetBytes($empData)
    $response = Invoke-WebRequest -Uri "http://localhost:8080/api/emp" -Method POST -ContentType "application/json; charset=utf-8" -Body $bytes -UseBasicParsing -TimeoutSec 5
    
    Write-Host "Status: $($response.StatusCode)" -ForegroundColor Green
    Write-Host "Response:" -ForegroundColor Yellow
    $response.Content | ConvertFrom-Json | ConvertTo-Json -Depth 10
} catch {
    Write-Host "Error occurred!" -ForegroundColor Red
    $statusCode = $_.Exception.Response.StatusCode.value__
    Write-Host "Status: $statusCode" -ForegroundColor Red
    
    if ($_.Exception.Response) {
        $reader = New-Object System.IO.StreamReader($_.Exception.Response.GetResponseStream())
        $body = $reader.ReadToEnd()
        Write-Host "Response body: $body" -ForegroundColor Yellow
    }
}

