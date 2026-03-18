# Multi-stage build for Core Java Assignment
# Stage 1: Build stage
FROM maven:3.9.6-eclipse-temurin-17 AS build

WORKDIR /usr/src/app

# Copy Maven configuration
COPY pom.xml .

# Download dependencies (caching layer)
RUN mvn -B -e -C -T 1C org.apache.maven.plugins:maven-dependency-plugin:3.1.2:go-offline

# Copy source code and test code
COPY src ./src
COPY test ./test

# Build the application (skip tests for faster build)
RUN mvn -B -e -T 1C clean package -DskipTests

# Stage 2: Runtime stage
FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

# Create directory for CSV files
RUN mkdir -p /app/CSV_files

# Copy the built JAR from build stage
COPY --from=build /usr/src/app/target/core-java-assignment.jar /app/app.jar

# Copy CSV data files
COPY CSV_files/*.csv /app/CSV_files/

# Expose port if needed (optional - for future enhancements)
# EXPOSE 8080

# Set environment variables
ENV DATA_DIRECTORY=/app/CSV_files
ENV JAVA_OPTS="-Xms256m -Xmx512m"

# Health check (optional)
HEALTHCHECK --interval=30s --timeout=3s --start-period=5s --retries=3 \
    CMD ps aux | grep java || exit 1

# Run the application
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar /app/app.jar"]

