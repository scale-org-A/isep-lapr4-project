@echo off
echo === Running ShoDrone app2 ===

rem Ensure the application is built
if not exist "shodrone.CAPP\target\CAPP-0.1.0.jar" (
    echo App2 JAR not found, building project first...
    call mvn -am -pl shodrone.app2 package -DskipTests
)

rem Run the application
java -jar shodrone.CAPP\target\CAPP-0.1.0.jar %*