FROM eclipse-temurin:21-jre

WORKDIR /app

COPY target/mailamclg.jar mailamclg.jar

EXPOSE 8085

ENTRYPOINT ["java", "-jar", "mailamclg.jar"]