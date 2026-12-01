
# Etapa 1: compilar o projeto com Maven
FROM maven:3.9.9-eclipse-temurin-17 AS build

WORKDIR /app

COPY pom.xml .
COPY src ./src

RUN mvn clean package -DskipTests

# Etapa 2: executar no Payara
FROM payara/server-full:6.2025.4-jdk17

COPY --from=build /app/target/infoi_luizFelype-1.0-SNAPSHOT.war \
    /opt/payara/deployments/infoi_luizFelype.war

EXPOSE 8080
