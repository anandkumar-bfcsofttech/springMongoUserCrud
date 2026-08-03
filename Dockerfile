# Use Java 21 runtime
FROM eclipse-temurin:21-jdk

WORKDIR /app

# Copy the built JAR
COPY target/springMongoUserCrud-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java","-jar","app.jar"]