# Build stage
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests
RUN echo "=== Files in target directory ===" && ls -la /app/target/

# Run stage
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY --from=build /app/target/*.war ./
RUN echo "=== Copied files ===" && ls -la /app/
CMD ["sh", "-c", "java -jar *.war"]
EXPOSE 8080
