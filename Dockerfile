# --- Stage 1: Build ---
# Use a Maven and Java 17 image to build the application
FROM maven:3.9-eclipse-temurin-17 AS build

# Set the working directory inside the container
WORKDIR /app

# Copy the pom.xml file to download dependencies first
COPY pom.xml .

# Download all dependencies (this is cached by Docker)
RUN mvn dependency:go-offline

# Copy the rest of the source code
COPY src ./src

# Build the application and create the executable .jar file
RUN mvn clean package -DskipTests

# --- Stage 2: Run ---
# Use a lightweight Java 17 Runtime image for the final container
FROM eclipse-temurin:17-jre-jammy

# Set the working directory
WORKDIR /app

# Copy the .jar file from the build stage
# The path is target/bookmanager-0.0.1-SNAPSHOT.jar (matches your pom.xml)
COPY --from=build /app/target/bookmanager-0.0.1-SNAPSHOT.jar app.jar

# Expose port 8080 (the port Spring Boot runs on)
EXPOSE 8080

# The command to run the application when the container starts
ENTRYPOINT ["java", "-jar", "app.jar"]

