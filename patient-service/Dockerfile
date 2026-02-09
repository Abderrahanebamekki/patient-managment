
FROM eclipse-temurin:21-jdk AS runner

WORKDIR /app

COPY target/patient-service-0.0.1-SNAPSHOT.jar  ./clapp.jar

EXPOSE 8080

# Change the ENTRYPOINT to look for 'clapp.jar'
ENTRYPOINT ["java", "-jar", "clapp.jar"]