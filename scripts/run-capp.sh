#!/usr/bin/env bash

# Run the ShoDrone CAPP application
# Usage: ./scripts/run-capp.sh

set -e

echo "=== Running ShoDrone CAPP ==="

# Ensure the application is built
if [ ! -f "shodrone.CAPP/target/CAPP-0.1.0.jar" ]; then
    echo "App2 JAR not found, building project first..."
    mvn -am -pl shodrone.CAPP package -DskipTests
fi

# Run the application
java -jar shodrone.CAPP/target/CAPP-0.1.0.jar "$@"