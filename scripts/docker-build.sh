#!/usr/bin/env bash

# Build Docker images for ShoDrone applications
# Usage: ./scripts/docker-build.sh

set -e

# Ensure the project is built
echo "=== Building ShoDrone project ==="
mvn clean package -DskipTests

# Build Docker image for app1
echo "=== Building Docker image for app1 ==="
docker build -t shodrone/backoffice:latest -f docker/backoffice/Dockerfile .

# Build Docker image for app2
echo "=== Building Docker image for app2 ==="
docker build -t shodrone/capp:latest -f docker/capp/Dockerfile .

echo "=== Docker images built successfully ==="
echo "To run: docker run -p 8080:8080 shodrone/app1:latest"
echo "To run: docker run -p 8081:8080 shodrone/app2:latest" 