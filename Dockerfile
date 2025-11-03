# syntax=docker/dockerfile:1

FROM maven:3.9.6-eclipse-temurin-17 AS build
WORKDIR /workspace

# Copia apenas os arquivos de definição para aproveitar camadas de cache
COPY pom.xml ./
COPY shared-kernel/pom.xml shared-kernel/
COPY booking-domain/pom.xml booking-domain/
COPY booking-application/pom.xml booking-application/
COPY persistence-infra/pom.xml persistence-infra/
COPY notification-infra/pom.xml notification-infra/
COPY scheduler-infra/pom.xml scheduler-infra/
COPY booking-api/pom.xml booking-api/

RUN mvn -B dependency:go-offline

# Copia o restante do código e realiza o build
COPY . .
RUN mvn -pl booking-api -am -DskipTests package

FROM eclipse-temurin:17-jre AS runtime
WORKDIR /app

COPY --from=build /workspace/booking-api/target/booking-api-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
