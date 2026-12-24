FROM eclipse-temurin:21-jre
COPY target/*.jar app.jar
ENTRYPOINT ["java", "-Xmx300m", "-jar", "/app.jar"]