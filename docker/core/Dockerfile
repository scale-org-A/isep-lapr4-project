FROM openjdk:11-jre-slim

WORKDIR /app

COPY shodrone.core/target/BackOffice-App-0.1.0.jar /app/app.jar

COPY shodrone.core/src/main/resources/ /app/resources/

ENTRYPOINT ["java", "-jar", "/app/app.jar"]

EXPOSE 8080 