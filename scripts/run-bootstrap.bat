@echo off
echo === Running ShoDrone Backoffice ===

rem Ensure the application is built
if not exist "shodrone.core\target\BackOffice-App-0.1.0.jar" (
    echo Core JAR not found, building project first...
    call mvn -am -pl shodrone.core package -DskipTests
)
if not exist "shodrone.core.app.console/target/App-Console-0.1.0.jar" (
    echo Console JAR not found, building project first...
    call mvn -am -pl shodrone.core.app.console package -DskipTests
)

rem Run the application
java -cp shodrone.core.app.bootstrap/target/App-Bootstrap-0.1.0.jar;shodrone.core.app.Bootstrap/target/dependency/*;shodrone.DL/target/DroneLanguage-Plugin-0.1.0.jar;shodrone.core.app.console/target/App-Console-0.1.0.jar;shodrone.core.app.console/target/dependency/* AuthzBootstrap %*
java -cp shodrone.core.app.bootstrap/target/App-Bootstrap-0.1.0.jar;shodrone.core.app.Bootstrap/target/dependency/*;shodrone.DL/target/DroneLanguage-Plugin-0.1.0.jar;shodrone.core.app.console/target/App-Console-0.1.0.jar;shodrone.core.app.console/target/dependency/* BaseBootstrap %*
