
# Etapa 1: compilar o projeto com Maven
FROM maven:3.9.9-eclipse-temurin-17 AS build

WORKDIR /app

COPY pom.xml .
COPY src ./src

RUN mvn clean package -DskipTests

# Etapa 2: executar no GlassFish 7.0.9
FROM ghcr.io/eclipse-ee4j/glassfish:7.0.9

COPY --from=build /app/target/infoi_luizFelype-1.0-SNAPSHOT.war \
    ${GLASSFISH_HOME}/glassfish/domains/domain1/autodeploy/infoi_luizFelype.war

EXPOSE 8080
