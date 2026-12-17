# Use Java 21 runtime
FROM eclipse-temurin:21-jre

# Set working directory
WORKDIR /app

# Copy Spring Boot JAR
COPY target/setup-service-0.0.1-SNAPSHOT.jar app.jar

# Expose application port
EXPOSE 2000

# Start Spring Boot application
ENTRYPOINT ["java", "-jar", "app.jar"]
