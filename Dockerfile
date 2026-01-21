

# 1️⃣ Build stage
FROM maven:3.9.9-eclipse-temurin-21 AS builder
WORKDIR /app

CMD ["mvn", "spring-boot:run"]



