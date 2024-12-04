FROM maven:3.6.3-jdk-11 AS builder

WORKDIR /app
COPY pom.xml .
COPY mvnw .
COPY .mvn ./.mvn
COPY src ./src

RUN chmod +x mvnw
RUN ./mvnw clean package -DskipTests

FROM openjdk:17-jdk-slim AS runtime

WORKDIR /app

COPY --from=builder /app/target/ds-2020-0.0.1-SNAPSHOT.jar app.jar
COPY --from=builder /app/src/main/resources/application.properties /app/application.properties

ENTRYPOINT ["java", "-jar", "app.jar", "--spring.config.location=/app/application.properties"]
