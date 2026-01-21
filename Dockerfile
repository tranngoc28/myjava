

# 1️⃣ Build stage
FROM maven:3.9.9-eclipse-temurin-21 AS builder
WORKDIR /app

# copy file cần thiết trước để cache dependency
COPY pom.xml .
RUN mvn dependency:go-offline

# copy source code
COPY src ./src

RUN mvn clean package -DskipTests
# 2️⃣ Run stage (nhẹ)
FROM eclipse-temurin:21-jre
WORKDIR /app

COPY --from=builder /app/target/*.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java","-jar","app.jar"]
