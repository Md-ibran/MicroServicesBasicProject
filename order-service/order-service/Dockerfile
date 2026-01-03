# 1️⃣ Base image (Java 17)
FROM eclipse-temurin:17-jdk-alpine

# 2️⃣ Working directory inside container
WORKDIR /app

# 3️⃣ JAR copy karo
COPY target/order-service-0.0.1-SNAPSHOT.jar app.jar

# 4️⃣ Port expose
EXPOSE 8082

# 5️⃣ App start command
ENTRYPOINT ["java", "-jar", "app.jar"]
