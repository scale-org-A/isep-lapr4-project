@echo off
setlocal enabledelayedexpansion

rem ShoDrone Project Utility Script
rem Usage: run.bat [command]

set "SCRIPT_DIR=scripts"

if "%~1"=="" (
    call :show_help
    exit /b 0
)

set "CMD=%~1"
shift

call :run_script %CMD% %*
exit /b %errorlevel%

:show_help
echo ShoDrone Project Utility Script
echo.
echo Usage: %0 [command]
echo.
echo Available commands:
echo   clean-build            - Clean and build the project
echo   run-bootstrap          - Run the ShoDrone Bootstrap
echo   run-backoffice         - Run the ShoDrone BackOffice
echo   run-backoffice-rest-app - Run the ShoDrone BackOffice REST API
echo   run-capp               - Run the ShoDrone CAPP
echo   test                   - Run all tests
echo   test-coverage          - Run tests with coverage report
echo   docker-build           - Build Docker images
echo   docker-run             - Run applications with Docker Compose
echo   generate-grammar [mod] - Generate ANTLR grammar for module
echo   generate-diagrams      - Generate PlantUML diagrams
echo.
echo Examples:
echo   %0 clean-build
echo   %0 run-backoffice
echo   %0 run-backoffice-rest-app
echo   %0 generate-grammar shodrone.DSL
exit /b 0

:run_script
set "CMD=%~1"
shift

if "%CMD%"=="clean-build" (
    call %SCRIPT_DIR%\clean-build.bat %*
) else if "%CMD%"=="run-bootstrap" (
    call %SCRIPT_DIR%\run-bootstrap.bat %*
) else if "%CMD%"=="run-backoffice" (
    call %SCRIPT_DIR%\run-backoffice.bat %*
) else if "%CMD%"=="run-backoffice-rest-app" (
    call %SCRIPT_DIR%\run-backoffice-rest-app.bat %*
) else if "%CMD%"=="run-capp" (
    call %SCRIPT_DIR%\run-capp.bat %*
) else if "%CMD%"=="test" (
    call %SCRIPT_DIR%\run-tests.bat %*
) else if "%CMD%"=="test-coverage" (
    call %SCRIPT_DIR%\run-tests-with-coverage.bat %*
) else if "%CMD%"=="docker-build" (
    call %SCRIPT_DIR%\docker-build.bat %*
) else if "%CMD%"=="docker-run" (
    call %SCRIPT_DIR%\docker-run.bat %*
) else if "%CMD%"=="generate-grammar" (
    call %SCRIPT_DIR%\generate-grammar.bat %*
) else if "%CMD%"=="generate-diagrams" (
    call generate-plantuml-diagrams.bat %*
) else (
    echo Unknown command: %CMD%
    echo.
    call :show_help
    exit /b 1
)
exit /b %errorlevel% 