# SPAPP - Spring Boot REST API

Emp(직원)와 Dept(부서) 테이블의 CRUD 및 Join 조회를 제공하는 Spring Boot REST API 애플리케이션.

## 기술 스택

| 항목 | 기술 |
|------|------|
| Framework | Spring Boot 3.2.0 |
| Language | Java 17 |
| Build | Gradle 8.5 (Wrapper 포함) |
| Database | SQLite (`spapp.db` 파일) |
| ORM | MyBatis 3.0.3 |
| Util | Lombok |
| Port | 8080 |

## 프로젝트 구조

```
spapp/
├── src/main/java/com/example/spapp/
│   ├── SpappApplication.java          # 진입점 (@MapperScan)
│   ├── config/
│   │   └── DatabaseInitializer.java   # 시작 시 schema.sql 자동 실행
│   ├── controller/
│   │   ├── EmpController.java         # /api/emp
│   │   ├── DeptController.java        # /api/dept
│   │   └── TestController.java        # /api/test (디버깅용)
│   ├── service/
│   │   ├── EmpService.java
│   │   └── DeptService.java
│   ├── mapper/
│   │   ├── EmpMapper.java
│   │   └── DeptMapper.java
│   └── entity/
│       ├── Emp.java                   # id, name, deptno
│       ├── Dept.java                  # deptno, deptnm
│       └── EmpDept.java              # Join 결과 DTO
├── src/main/resources/
│   ├── application.properties
│   ├── schema.sql                     # DDL (emp, dept)
│   └── mapper/                        # MyBatis XML 매퍼
├── testscript/                        # API 테스트 스크립트
├── check-and-run.ps1                  # 빌드 확인 + 기존 프로세스 정리 + 실행
├── start-app.ps1                      # 기존 프로세스 정리 + 실행
├── stop-app.ps1                       # 8080 포트 프로세스 종료
└── build.gradle
```

## 실행 방법

### 필수 요구사항

- Java 17 이상
- Windows 10/11 (PowerShell)

### 실행

```powershell
cd spapp

# 방법 1: 자동 실행 (기존 프로세스 정리 → 빌드 확인 → 실행) ← 권장
.\check-and-run.ps1

# 방법 2: Gradle 직접 실행
.\gradlew.bat bootRun

# 방법 3: JAR 빌드 후 실행
.\gradlew.bat clean build -x test
java -jar build\libs\spapp-0.0.1-SNAPSHOT.jar
```

시작 후 `http://localhost:8080` 에서 접근 가능.

### 종료

```powershell
.\stop-app.ps1
```

## DB 스키마

```sql
CREATE TABLE IF NOT EXISTS dept (
    deptno VARCHAR(4) PRIMARY KEY,
    deptnm VARCHAR(20)
);

CREATE TABLE IF NOT EXISTS emp (
    id     VARCHAR(4) PRIMARY KEY,
    name   VARCHAR(20),
    deptno VARCHAR(4)
);
```

앱 시작 시 `DatabaseInitializer`가 `schema.sql`을 자동 실행하므로 별도 DB 생성 불필요.

## API 엔드포인트

### Emp (직원) - `/api/emp`

| Method | URL | 설명 |
|--------|-----|------|
| GET | `/api/emp` | 전체 조회 |
| GET | `/api/emp/{id}` | ID로 조회 |
| GET | `/api/emp/name/{name}` | 이름으로 조회 |
| POST | `/api/emp` | 추가 `{"id","name","deptno"}` |
| DELETE | `/api/emp/{id}` | 삭제 |
| GET | `/api/emp/join` | Emp-Dept Join 전체 |
| GET | `/api/emp/join/name/{name}` | Join 이름 검색 |

### Dept (부서) - `/api/dept`

| Method | URL | 설명 |
|--------|-----|------|
| GET | `/api/dept` | 전체 조회 |
| GET | `/api/dept/{deptno}` | 부서번호로 조회 |
| POST | `/api/dept` | 추가 `{"deptno","deptnm"}` |
| DELETE | `/api/dept/{deptno}` | 삭제 |

### Test (디버깅) - `/api/test`

| Method | URL | 설명 |
|--------|-----|------|
| GET | `/api/test/tables` | 테이블 목록 |
| GET | `/api/test/dept-structure` | dept 컬럼 정보 |
| GET | `/api/test/emp-structure` | emp 컬럼 정보 |
| GET | `/api/test/schema` | 전체 스키마 + CREATE문 |

## 사용 예시

### PowerShell

```powershell
# 부서 추가
$json = '{"deptno":"0001","deptnm":"개발팀"}'
$bytes = [System.Text.Encoding]::UTF8.GetBytes($json)
Invoke-WebRequest -Uri "http://localhost:8080/api/dept" -Method POST -ContentType "application/json; charset=utf-8" -Body $bytes

# 직원 추가
$json = '{"id":"0001","name":"홍길동","deptno":"0001"}'
$bytes = [System.Text.Encoding]::UTF8.GetBytes($json)
Invoke-WebRequest -Uri "http://localhost:8080/api/emp" -Method POST -ContentType "application/json; charset=utf-8" -Body $bytes

# 조회
Invoke-WebRequest -Uri "http://localhost:8080/api/emp" -Method GET
Invoke-WebRequest -Uri "http://localhost:8080/api/emp/join" -Method GET
```

### curl (Git Bash)

```bash
curl http://localhost:8080/api/emp
curl -X POST http://localhost:8080/api/emp \
  -H "Content-Type: application/json" \
  -d '{"id":"0001","name":"홍길동","deptno":"0001"}'
```

## 테스트 스크립트

`testscript/` 폴더에 준비된 스크립트:

```powershell
.\testscript\test-api.ps1              # 전체 API 테스트
.\testscript\test-dept-insert.ps1      # 부서 추가
.\testscript\test-emp-insert.ps1       # 직원 추가
.\testscript\test-emp-insert-0001.ps1  # 직원 추가 (id:0001)
.\testscript\test-emp-select-all.ps1   # 직원 전체 조회
.\testscript\test-emp-dept-join.ps1    # Join 조회
```

## DB 직접 접근

```bash
sqlite3 spapp.db
.tables
SELECT * FROM emp;
SELECT * FROM dept;
```
