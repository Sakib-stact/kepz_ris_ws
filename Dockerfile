FROM eclipse-temurin:17-jre-alpine
WORKDIR /usr/src/myapp
COPY target/kepz_ws-3.2.8.jar app.jar
#CMD ["java", "-jar", "E:/ATI/workspace/WEB/kepz/target/kepz_ws-3.2.8.jar"]
ENTRYPOINT ["java", "-jar", "app.jar"]