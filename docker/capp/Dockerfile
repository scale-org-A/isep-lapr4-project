FROM openjdk:11-jre-slim

WORKDIR /app

COPY shodrone.DSL/target/CAPP-0.1.0.jar /app/app.jar

COPY shodrone.DSL/src/main/resources/ /app/resources/

ENTRYPOINT ["java", "-jar", "/app/app.jar"]

EXPOSE 8080 