#!/usr/bin/env bash

# Run all tests in the ShoDrone project
# Usage: ./scripts/run-tests.sh [maven-options]

set -e

echo "=== Running all tests for ShoDrone project ==="
mvn test $@
echo "=== Tests completed ===" 