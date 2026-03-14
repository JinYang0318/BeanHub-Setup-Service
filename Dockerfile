# Use official OpenJDK 17 runtime
FROM eclipse-temurin:21-jdk

# Set working directory
WORKDIR /app

# Copy the Spring Boot jar into the container
COPY target/setup-service-0.0.1-SNAPSHOT.jar app.jar

# Expose the port the service runs on
EXPOSE 2000

# Run the Spring Boot application
ENTRYPOINT ["java","-jar","app.jar"]