@echo off

rem Run ShoDrone applications with Docker Compose
rem Usage: scripts\docker-run.bat

rem Ensure the project is built
echo === Building ShoDrone project ===
call mvn clean package -DskipTests

rem Create config directory if it doesn't exist
if not exist "config" mkdir config

rem Run with docker-compose
echo === Starting ShoDrone applications with Docker Compose ===
docker-compose up --build %*

rem To run in detached mode, add "-d" parameter
rem Example: scripts\docker-run.bat -d 