
FROM payara/server-full:6.2025.4-jdk17

COPY target/infoi_luizFelype-1.0-SNAPSHOT.war \
     $DEPLOY_DIR/infoi_luizFelype.war

EXPOSE 8080
