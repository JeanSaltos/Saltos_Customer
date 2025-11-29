FROM eclipse-temurin:17-jdk-alpine

LABEL maintainer="jmsaltos1@espe.edu.ec"

WORKDIR /app


COPY target/Saltos_Customer-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]