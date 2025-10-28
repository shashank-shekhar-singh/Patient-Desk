# ===== Step 1: Build the app =====
FROM maven:3.9.6-eclipse-temurin-17 AS builder
WORKDIR /app
COPY pom.xml .
#RUN mvn dependency:go-offline -B
COPY src ./src
RUN mvn clean package -DskipTests

# ===== Step 2: Run the app =====
FROM openjdk:17-jdk AS runner
WORKDIR /app
COPY --from=builder ./app/target/billing-service.jar ./app.jar
EXPOSE 4001
EXPOSE 9001
ENTRYPOINT ["java", "-jar", "app.jar"]