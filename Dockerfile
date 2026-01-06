# Build Stage
FROM eclipse-temurin:21-jdk-jammy as build

WORKDIR /workspace/app

COPY common-build/ .
COPY . ./services/review

RUN chmod +x ./gradlew
RUN ./gradlew :services:review:build -x test

RUN mv /workspace/app/services/review/build/libs/review.jar /workspace/app/services/review/build/libs/app.jar

# Package Stage
FROM eclipse-temurin:21-jdk-jammy
WORKDIR /app
COPY --from=build /workspace/app/services/review/build/libs/app.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","app.jar"]
