FROM maven:3.8.5-openjdk-17 as builder
WORKDIR /client
COPY pom.xml .
RUN mvn dependency:go-offline
COPY src/ ./src/
RUN mvn clean package -DskipTests=true

FROM eclipse-temurin:17-jre-alpine as prod
RUN mkdir /client
COPY --from=builder /client/target/*.jar client.jar
#WORKDIR /client
EXPOSE 8888
ENTRYPOINT ["java","-jar","/client.jar"]
