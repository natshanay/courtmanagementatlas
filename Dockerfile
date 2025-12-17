FROM eclipse-temurin:17-jdk-alpine

WORKDIR /app

COPY target/*.jar app.jar

RUN mkdir -p /app/uploads

# Create group and user correctly for Alpine
RUN addgroup -S spring && adduser -S spring -G spring

# Run as non-root user for security
USER spring:spring

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]