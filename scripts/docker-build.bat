@echo off

rem Build Docker images for ShoDrone applications
rem Usage: scripts\docker-build.bat

rem Ensure the project is built
echo === Building ShoDrone project ===
call mvn clean package -DskipTests

rem Build Docker image for app1
echo === Building Docker image for app1 ===
docker build -t shodrone/app1:latest -f docker/app1/Dockerfile .

rem Build Docker image for app2
echo === Building Docker image for app2 ===
docker build -t shodrone/app2:latest -f docker/app2/Dockerfile .

echo === Docker images built successfully ===
echo To run: docker run -p 8080:8080 shodrone/app1:latest
echo To run: docker run -p 8081:8080 shodrone/app2:latest 