@echo off
echo === Running ShoDrone Backoffice REST API ===

rem Ensure the application is built
if not exist "shodrone.core.restapp\target\shodrone.core.restapp-0.1.0.jar" (
    echo REST App JAR not found, building project first...
    call mvn -am -pl shodrone.core.restapp package -DskipTests
)

rem Run the Spring Boot application
echo Starting Spring Boot REST API on port 3002...
java -jar shodrone.core.restapp\target\shodrone.core.restapp-0.1.0.jar %* 