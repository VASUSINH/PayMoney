FROM maven:3.9-eclipse-temurin-21 AS build

WORKDIR /app

COPY . .

RUN --mount=type=cache,target=/root/.m2 \
    mvn -B -pl wallet-service -am clean package -DskipTests \
    -Dmaven.wagon.http.retryHandler.count=10 \
    -Dmaven.wagon.http.retryHandler.requestSentEnabled=true \
    -Dhttp.keepAlive=false \
    -Daether.connector.http.connectionMaxTtl=25

FROM eclipse-temurin:21-jre

WORKDIR /app

COPY --from=build /app/wallet-service/target/*.jar app.jar

EXPOSE 8082

ENTRYPOINT ["java", "-Duser.timezone=Asia/Kolkata", "-jar", "app.jar"]
