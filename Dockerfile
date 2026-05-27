FROM amazoncorretto:17-al2-native-jdk
VOLUME /user/local/docker
ARG JAR_FILE=/target/api-admin-po-svc*.jar
COPY ${JAR_FILE} api-admin-po-svc.jar
EXPOSE 8080
ENTRYPOINT ["java", "-Djava.security.egd=file:/dev/./urandom", "-jar", "api-admin-po-svc.jar"]