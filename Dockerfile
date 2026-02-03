FROM maven:3.9.9-eclipse-temurin-21

# Thiết lập thư mục làm việc
WORKDIR /app

# Copy file pom.xml trước để tận dụng cache của Docker cho các dependency
COPY pom.xml .
RUN mvn dependency:go-offline

# Copy toàn bộ code vào container
COPY . .

# Chỉ khai báo cổng, việc map cổng sẽ do compose lo
EXPOSE 8080 5005