# Stage 1: build the jar. This image has the full JDK.
FROM eclipse-temurin:21-jdk AS build
WORKDIR /app

# Dependencies first: Docker reuses this layer until pom.xml changes
COPY mvnw pom.xml ./
COPY .mvn .mvn
RUN ./mvnw -B -q dependency:go-offline

COPY src src
# Tests need Docker (Testcontainers), so run them before pushing, not here
RUN ./mvnw -B -q package -DskipTests

# Stage 2: run it. Only the Java runtime and the jar, so the image is smaller.
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar

# Don't run as the root user
USER 1000

ENTRYPOINT ["java", "-XX:MaxRAMPercentage=70", "-jar", "app.jar"]
