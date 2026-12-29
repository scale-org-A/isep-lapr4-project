#!/usr/bin/env bash

# Run ShoDrone applications with Docker Compose
# Usage: ./scripts/docker-run.sh

set -e

# Ensure the project is built
echo "=== Building ShoDrone project ==="
mvn clean package -DskipTests

# Create config directory if it doesn't exist
mkdir -p config

# Run with docker-compose
echo "=== Starting ShoDrone applications with Docker Compose ==="
docker-compose up --build $@

# To run in detached mode, use:
# docker-compose up --build -d 