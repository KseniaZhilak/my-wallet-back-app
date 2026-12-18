FROM amazoncorretto:17-alpine
WORKDIR /opt/wallet
COPY target/*.jar wallet.jar
ENTRYPOINT ["java", "-jar", "wallet.jar"]