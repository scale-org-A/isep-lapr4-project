#!/usr/bin/env bash

# Run the ShoDrone app1 application
# Usage: ./scripts/run-backoffice.sh

set -e

echo "=== Running ShoDrone Backoffice App ==="

# Ensure the application is built
if [ ! -f "shodrone.core/target/BackOffice-App-0.1.0.jar" ]; then
    echo "Core JAR not found, building project first..."
    mvn -am -pl shodrone.core package -DskipTests
fi

if [ ! -f "shodrone.core.app.console/target/App-Console-0.1.0.jar" ]; then
    echo "App Console JAR not found, building project first..."
    mvn -am -pl shodrone.core.app.console package -DskipTests
fi

# Run the application
#java -jar shodrone.core/target/BackOffice-App-0.1.0.jar "$@"
java -cp shodrone.core.app.bootstrap/target/App-Bootstrap-0.1.0.jar:shodrone.core.app.Bootstrap/target/dependency/*:shodrone.DL/target/DroneLanguage-Plugin-0.1.0.jar:shodrone.core.app.console/target/App-Console-0.1.0.jar:shodrone.core.app.console/target/dependency/* \
    AuthzBootstrap "$@"
java -cp shodrone.core.app.bootstrap/target/App-Bootstrap-0.1.0.jar:shodrone.core.app.Bootstrap/target/dependency/*:shodrone.DL/target/DroneLanguage-Plugin-0.1.0.jar:shodrone.core.app.console/target/App-Console-0.1.0.jar:shodrone.core.app.console/target/dependency/* \
    BaseBootstrap "$@"
