# Server 2: gRPC add-service
FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

# build/libs 안에 있는 jar 하나를 app.jar로 복사
ARG JAR_FILE=build/libs/*.jar
COPY ${JAR_FILE} app.jar

# gRPC 포트
EXPOSE 50051

ENTRYPOINT ["java","-jar","/app/app.jar"]
