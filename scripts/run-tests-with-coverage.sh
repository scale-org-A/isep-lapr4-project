#!/usr/bin/env bash

# Run all tests with coverage in the ShoDrone project
# Usage: ./scripts/run-tests-with-coverage.sh

set -e

echo "=== Running all tests with coverage for ShoDrone project ==="
mvn clean verify jacoco:report
echo "=== Tests and coverage report completed ==="
echo "=== Coverage reports can be found in target/site/jacoco/ of each module ===" 