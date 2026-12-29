#!/usr/bin/env bash

# Run the ShoDrone Backoffice REST API application
# Usage: ./scripts/run-backoffice-rest-app.sh

set -e

echo "=== Running ShoDrone Backoffice REST API ==="

# Ensure the application is built
if [ ! -f "shodrone.core.restapp/target/shodrone.core.restapp-0.1.0.jar" ]; then
    echo "REST App JAR not found, building project first..."
    mvn -am -pl shodrone.core.restapp package -DskipTests
fi

# Run the Spring Boot application
echo "Starting Spring Boot REST API on port 3002..."
java -jar shodrone.core.restapp/target/shodrone.core.restapp-0.1.0.jar "$@" 