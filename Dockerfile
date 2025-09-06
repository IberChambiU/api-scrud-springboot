# Dockerfile para Spring Boot + MySQL
FROM eclipse-temurin:24-jre

WORKDIR /app

COPY target/demo-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 3005

ENTRYPOINT ["java", "-jar", "app.jar"]
