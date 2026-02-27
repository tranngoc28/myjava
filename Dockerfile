# ===========================
# 1?? Build stage: dung Maven ?? build project
# ===========================
FROM maven:3.9.9-eclipse-temurin-21 AS builder

# Set working directory
WORKDIR /app

# Copy pom.xml va t?i dependencies offline ?? build nhanh
COPY pom.xml .
RUN mvn dependency:go-offline

# Copy toan b? source code vao container
COPY . .

# Build project va t?o jar (b? test ?? nhanh h?n)
RUN mvn clean package -DskipTests

# ===========================
# 2?? Runtime stage: ch? dung Java runtime
# ===========================
FROM eclipse-temurin:21-jdk

# Set working directory
WORKDIR /app

# Copy jar ?a build t? build stage
COPY --from=builder /app/target/myjavaproject-0.0.1-SNAPSHOT.jar app.jar

# M? port Spring Boot va port debug n?u mu?n
EXPOSE 8080 5005

# Run jar
ENTRYPOINT ["java","-jar","app.jar"]

# ===========================
# Notes:
# - Dockerfile nay khong ?nh h??ng Dockerfile.master hay Dockerfile.testLogin
# - Dung ?? test g?p tinh n?ng, ho?c ch?y production
# - N?u mu?n ch?y dev tr?c ti?p v?i Maven, v?n dung Dockerfile.master rieng