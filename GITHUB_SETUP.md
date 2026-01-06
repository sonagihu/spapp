# GitHub 업로드 가이드

이 문서는 프로젝트를 GitHub에 업로드하는 방법을 안내합니다.

## 사전 준비

1. **Git 설치 확인**
   ```powershell
   git --version
   ```
   Git이 설치되어 있지 않다면: https://git-scm.com/downloads

2. **GitHub 계정 준비**
   - GitHub 계정이 필요합니다: https://github.com

## 단계별 업로드 방법

### 1단계: Git 저장소 초기화

```powershell
cd D:\devhome\repositories\fwvs\spapp

# Git 저장소 초기화
git init

# 또는 자동화 스크립트 사용
.\setup-git.ps1
```

### 2단계: 파일 추가 및 커밋

```powershell
# 모든 파일 추가
git add .

# 커밋 메시지와 함께 커밋
git commit -m "Initial commit: Spring Boot REST API with SQLite and MyBatis"
```

### 3단계: GitHub에서 새 저장소 생성

1. GitHub 웹사이트 접속: https://github.com
2. 우측 상단의 **+** 버튼 클릭 → **New repository**
3. 저장소 정보 입력:
   - **Repository name**: `spapp` (또는 원하는 이름)
   - **Description**: "Spring Boot REST API Application with SQLite and MyBatis"
   - **Visibility**: Public 또는 Private 선택
   - **Initialize this repository with**: 체크하지 않음 (이미 로컬에 파일이 있으므로)
4. **Create repository** 클릭

### 4단계: 원격 저장소 연결 및 푸시

GitHub에서 생성한 저장소의 URL을 복사한 후:

```powershell
# 원격 저장소 추가 (YOUR_USERNAME을 실제 GitHub 사용자명으로 변경)
git remote add origin https://github.com/YOUR_USERNAME/spapp.git

# 또는 SSH 사용 시
git remote add origin git@github.com:YOUR_USERNAME/spapp.git

# 기본 브랜치를 main으로 설정 (필요한 경우)
git branch -M main

# GitHub에 푸시
git push -u origin main
```

### 5단계: 인증 (필요한 경우)

GitHub에 푸시할 때 인증이 필요할 수 있습니다:
- **Personal Access Token** 사용 (권장)
- 또는 **GitHub CLI** 사용

## Personal Access Token 생성 방법

1. GitHub → Settings → Developer settings → Personal access tokens → Tokens (classic)
2. **Generate new token (classic)** 클릭
3. 권한 선택: `repo` 체크
4. 토큰 생성 후 복사
5. 푸시 시 비밀번호 대신 토큰 사용

## 한 번에 실행하는 스크립트

```powershell
# Git 초기화 및 커밋
.\setup-git.ps1
git add .
git commit -m "Initial commit: Spring Boot REST API with SQLite and MyBatis"

# GitHub 저장소 URL 설정 (YOUR_USERNAME 변경 필요)
$repoUrl = "https://github.com/YOUR_USERNAME/spapp.git"
git remote add origin $repoUrl
git branch -M main
git push -u origin main
```

## 주의사항

- `.gitignore` 파일에 의해 다음 파일들은 제외됩니다:
  - `build/` 디렉토리
  - `*.db`, `*.sqlite` 파일 (데이터베이스 파일)
  - IDE 설정 파일들

- 데이터베이스 파일(`spapp.db`)은 GitHub에 업로드되지 않습니다.
- 필요하다면 `schema.sql` 파일로 데이터베이스 구조를 공유할 수 있습니다.

## 문제 해결

### 인증 오류
```powershell
# Personal Access Token 사용
git remote set-url origin https://YOUR_TOKEN@github.com/YOUR_USERNAME/spapp.git
```

### 원격 저장소 변경
```powershell
# 기존 원격 저장소 제거
git remote remove origin

# 새로운 원격 저장소 추가
git remote add origin https://github.com/YOUR_USERNAME/spapp.git
```

### 강제 푸시 (주의: 사용 시 신중하게)
```powershell
git push -u origin main --force
```

