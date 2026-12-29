#!/usr/bin/env bash

# Clean and build the project with all dependencies
# Usage: ./scripts/clean-build.sh [maven-options]

set -e

echo "=== Cleaning and building ShoDrone project ==="
mvn clean dependency:copy-dependencies package -DskipTests $@
echo "=== Build completed successfully ==="
