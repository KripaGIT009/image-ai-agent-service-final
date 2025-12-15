
FROM eclipse-temurin:21-jdk
WORKDIR /app
COPY target/image-ai-agent-service.jar app.jar
ENTRYPOINT ["java","-jar","app.jar"]
