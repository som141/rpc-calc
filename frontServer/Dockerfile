# Java 21 런타임 이미지
FROM eclipse-temurin:21-jre-alpine

# 작업 디렉터리
WORKDIR /app

# Gradle이 만든 fat JAR 복사 (이름 바뀌어도 *.jar 로 잡히게)
ARG JAR_FILE=build/libs/*.jar
COPY ${JAR_FILE} app.jar

# 웹 서버 포트
EXPOSE 8080

# Spring Boot 실행
ENTRYPOINT ["java","-jar","/app/app.jar"]
