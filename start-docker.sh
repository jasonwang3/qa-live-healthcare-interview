#!/usr/bin/env bash
# docker-compose 启动脚本：启动 MySQL + phpMyAdmin
# 用法: ./start-docker.sh  或  bash start-docker.sh

set -e

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
cd "$SCRIPT_DIR"

echo ">>> Checking Docker..."
if ! command -v docker &> /dev/null; then
  echo "Error: Docker is not installed or not in PATH." >&2
  exit 1
fi
if ! docker info &> /dev/null; then
  echo "Error: Docker daemon is not running." >&2
  exit 1
fi

echo ">>> Starting docker-compose (MySQL + phpMyAdmin)..."
docker compose up -d

echo ">>> Waiting for MySQL to be healthy..."
for i in {1..30}; do
  if docker compose exec -T mysql mysqladmin ping -h localhost -u root -proot &> /dev/null; then
    echo ">>> MySQL is ready."
    break
  fi
  if [ "$i" -eq 30 ]; then
    echo "Warning: MySQL health check timed out. Services may still be starting." >&2
    break
  fi
  sleep 2
done

echo ""
echo ">>> Services are up."
echo "    MySQL:       localhost:3306 (qa_user / qa_user_pwd)"
echo "    phpMyAdmin:  http://localhost:8081"
echo ""
echo "Stop with: docker compose down"
