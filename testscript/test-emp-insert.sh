#!/bin/bash
# Emp table insert 테스트 스크립트 (Git Bash용)

echo "=== Emp Table Insert ==="
echo ""

# Insert할 데이터
curl -X POST http://localhost:8080/api/emp \
  -H "Content-Type: application/json; charset=utf-8" \
  -d '{"id":"0001","name":"KJT","deptno":""}' \
  -w "\n\nHTTP Status: %{http_code}\n"

