# Spring Boot REST API Application

Spring Boot 기반의 REST API 애플리케이션으로, emp(직원)와 dept(부서) 테이블을 관리하는 기능을 제공합니다.

## 기술 스택

- **Framework**: Spring Boot 3.2.0
- **Language**: Java 17
- **Build Tool**: Gradle
- **Database**: SQLite
- **ORM**: MyBatis
- **Server Port**: 8080

## 프로젝트 구조

```
spapp/
├── src/
│   └── main/
│       ├── java/com/example/spapp/
│       │   ├── controller/     # REST API 컨트롤러
│       │   ├── service/        # 비즈니스 로직
│       │   ├── mapper/         # MyBatis 매퍼 인터페이스
│       │   ├── entity/         # 엔티티 클래스
│       │   └── config/         # 설정 클래스
│       └── resources/
│           ├── mapper/         # MyBatis XML 매퍼
│           ├── schema.sql       # 데이터베이스 스키마
│           └── application.properties
├── testscript/                 # 테스트 스크립트
├── build.gradle
└── README.md
```

## 데이터베이스 스키마

### dept 테이블
- `deptno` VARCHAR(4) PRIMARY KEY
- `deptnm` VARCHAR(20)

### emp 테이블
- `id` VARCHAR(4) PRIMARY KEY
- `name` VARCHAR(20)
- `deptno` VARCHAR(4)

## 실행 방법

### 1. 프로젝트 빌드

```powershell
.\gradlew.bat clean build
```

### 2. 애플리케이션 실행

#### 방법 1: 스크립트 사용 (권장)
```powershell
.\check-and-run.ps1
```

#### 방법 2: Gradle 직접 실행
```powershell
.\gradlew.bat bootRun
```

#### 방법 3: JAR 파일 실행
```powershell
java -jar build\libs\spapp-0.0.1-SNAPSHOT.jar
```

### 3. 애플리케이션 종료

#### 방법 1: 스크립트 사용
```powershell
.\stop-app.ps1
```

#### 방법 2: 포트로 프로세스 종료
```powershell
Get-NetTCPConnection -LocalPort 8080 -ErrorAction SilentlyContinue | ForEach-Object { Stop-Process -Id $_.OwningProcess -Force }
```

## API 엔드포인트

### Emp (직원) API

#### 전체 직원 조회
```
GET /api/emp
```

#### ID로 직원 조회
```
GET /api/emp/{id}
```

#### 이름으로 직원 조회
```
GET /api/emp/name/{name}
```

#### 직원 추가
```
POST /api/emp
Content-Type: application/json

{
  "id": "0001",
  "name": "홍길동",
  "deptno": "0001"
}
```

#### 직원 삭제
```
DELETE /api/emp/{id}
```

#### Emp-Dept Join 조회 (전체)
```
GET /api/emp/join
```

#### Emp-Dept Join 조회 (이름으로)
```
GET /api/emp/join/name/{name}
```

### Dept (부서) API

#### 전체 부서 조회
```
GET /api/dept
```

#### 부서번호로 부서 조회
```
GET /api/dept/{deptno}
```

#### 부서 추가
```
POST /api/dept
Content-Type: application/json

{
  "deptno": "0001",
  "deptnm": "개발팀"
}
```

#### 부서 삭제
```
DELETE /api/dept/{deptno}
```

### Test API

#### 테이블 목록 조회
```
GET /api/test/tables
```

#### 테이블 구조 조회
```
GET /api/test/dept-structure
GET /api/test/emp-structure
```

#### 전체 스키마 조회
```
GET /api/test/schema
```

## 테스트 스크립트 사용법

모든 테스트 스크립트는 `testscript/` 디렉토리에 있습니다.

### PowerShell 스크립트

```powershell
# Emp 전체 조회
.\testscript\test-emp-select-all.ps1

# Emp 추가 (id: 0001, name: KJT, deptno: 0001)
.\testscript\test-emp-insert-0001.ps1

# Emp 추가 (deptno 없이)
.\testscript\test-emp-insert.ps1

# Dept 추가 (deptno: 0001, deptnm: devteam)
.\testscript\test-dept-insert.ps1

# Emp-Dept Join 조회 (전체)
.\testscript\test-emp-dept-join.ps1

# 전체 API 테스트
.\testscript\test-api.ps1
```

### Git Bash 스크립트

```bash
# Emp 전체 조회
./testscript/test-emp-select-all.sh

# Emp 추가
./testscript/test-emp-insert.sh
```

### JSON 테스트 데이터 파일

```powershell
# JSON 파일을 사용한 테스트
$json = Get-Content -Path "testscript\test-dept1.json" -Raw -Encoding UTF8
$bytes = [System.Text.Encoding]::UTF8.GetBytes($json)
Invoke-WebRequest -Uri "http://localhost:8080/api/dept" -Method POST -ContentType "application/json; charset=utf-8" -Body $bytes
```

## 직접 API 호출 예제

### PowerShell

```powershell
# GET 요청
Invoke-WebRequest -Uri "http://localhost:8080/api/emp" -Method GET -UseBasicParsing

# POST 요청
$json = '{"id":"0001","name":"KJT","deptno":"0001"}'
$bytes = [System.Text.Encoding]::UTF8.GetBytes($json)
Invoke-WebRequest -Uri "http://localhost:8080/api/emp" -Method POST -ContentType "application/json; charset=utf-8" -Body $bytes
```

### curl (Git Bash)

```bash
# GET 요청
curl http://localhost:8080/api/emp

# POST 요청
curl -X POST http://localhost:8080/api/emp \
  -H "Content-Type: application/json" \
  -d '{"id":"0001","name":"KJT","deptno":"0001"}'
```

## 데이터베이스 접속

SQLite 데이터베이스 파일: `spapp.db`

### SQLite CLI 사용

```bash
sqlite3 spapp.db

# 테이블 목록
.tables

# 스키마 확인
.schema dept
.schema emp

# 데이터 조회
SELECT * FROM emp;
SELECT * FROM dept;
```

### SQLite GUI 도구

- **DB Browser for SQLite**: https://sqlitebrowser.org/
- **DBeaver**: https://dbeaver.io/

## 주요 기능

1. ✅ Emp 테이블 CRUD (Create, Read, Delete)
2. ✅ Dept 테이블 CRUD (Create, Read, Delete)
3. ✅ Emp와 Dept 테이블 Join 조회
4. ✅ 이름으로 직원 조회
5. ✅ MyBatis를 사용한 데이터베이스 연동
6. ✅ SQLite 데이터베이스 사용

## 개발 환경

- Java 17 이상
- Gradle 8.5
- Windows 10/11 (PowerShell)

## 라이선스

이 프로젝트는 예제 프로젝트입니다.

