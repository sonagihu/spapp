# Git 저장소 초기화 및 커밋 스크립트

Write-Host "=== Git 저장소 설정 ===" -ForegroundColor Cyan
Write-Host ""

# Git이 설치되어 있는지 확인
if (-not (Get-Command git -ErrorAction SilentlyContinue)) {
    Write-Host "Git이 설치되어 있지 않습니다." -ForegroundColor Red
    Write-Host "Git을 설치하거나 PATH에 추가해주세요." -ForegroundColor Yellow
    exit 1
}

Write-Host "Git 버전:" -ForegroundColor Green
git --version
Write-Host ""

# Git 저장소 초기화 (이미 있으면 스킵)
if (-not (Test-Path ".git")) {
    Write-Host "Git 저장소 초기화 중..." -ForegroundColor Yellow
    git init
    Write-Host "Git 저장소가 초기화되었습니다." -ForegroundColor Green
} else {
    Write-Host "Git 저장소가 이미 초기화되어 있습니다." -ForegroundColor Green
}

Write-Host ""
Write-Host "=== 파일 상태 확인 ===" -ForegroundColor Cyan
git status

Write-Host ""
Write-Host "=== 다음 단계 ===" -ForegroundColor Cyan
Write-Host "1. git add ." -ForegroundColor Yellow
Write-Host "2. git commit -m 'Initial commit'" -ForegroundColor Yellow
Write-Host "3. GitHub에서 새 저장소 생성" -ForegroundColor Yellow
Write-Host "4. git remote add origin <repository-url>" -ForegroundColor Yellow
Write-Host "5. git push -u origin main" -ForegroundColor Yellow

