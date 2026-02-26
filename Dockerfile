# Use Java 21 runtime
FROM eclipse-temurin:21-jdk

WORKDIR /app

# Copy jar đã build
COPY target/myjavaproject-0.0.1-SNAPSHOT.jar app.jar

# Run jar
ENTRYPOINT ["java","-jar","app.jar"]