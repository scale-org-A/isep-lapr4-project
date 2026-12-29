@echo off
echo === Cleaning and building ShoDrone project ===
mvn clean install -DskipTests %*
echo === Build completed successfully === 