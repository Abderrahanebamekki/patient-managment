FROM eclipse-temurin:21-jdk AS runner

WORKDIR /app

COPY target/billing-service-0.0.1-SNAPSHOT.jar  ./billing.jar

EXPOSE 8081

# Change the ENTRYPOINT to look for 'clapp.jar'
ENTRYPOINT ["java", "-jar", "billing.jar"]