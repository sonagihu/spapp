#!/bin/bash
# Emp table 전체 조회 테스트 스크립트 (Git Bash용)

echo "=== Emp Table 전체 조회 ==="
echo ""

curl -X GET http://localhost:8080/api/emp \
  -H "Content-Type: application/json" \
  -w "\n\nHTTP Status: %{http_code}\n"

