# ---- Stage 1: Build with Maven ----
FROM maven:3.9.9-eclipse-temurin-21-alpine AS build

WORKDIR /usr/back-end

# Copy Maven config and download dependencies
COPY pom.xml .
RUN mvn dependency:go-offline

# Copy the source code
COPY src ./src

# Build the project (skip tests for speed)
RUN mvn clean package -DskipTests

# ---- Stage 2: Run with minimal JDK ----
FROM eclipse-temurin:21-jre

WORKDIR /usr/back-end

# Copy the built JAR file from the build stage
COPY --from=build /usr/back-end/target/*.jar app.jar

# Expose the application port (update to 8080 if your Spring Boot app uses default)
EXPOSE 8080

# Run the Spring Boot application
ENTRYPOINT ["java", "-jar", "app.jar"]
