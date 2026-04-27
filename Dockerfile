# Use Maven + Java 17 image
FROM maven:3.9-eclipse-temurin-17

# Set working directory
WORKDIR /app

# Copy project files
COPY . .

# Build the project
RUN mvn clean package -DskipTests

# Expose port
EXPOSE 8071

# Run the jar
CMD ["java", "-jar", "target/app-0.0.1-SNAPSHOT.jar"]