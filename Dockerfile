FROM eclipse-temurin:17-jre

#Create a folder inside a container and further operations will be done inside this folder
WORKDIR /app

#Copy to /app/app.jar
COPY target/TutorialBackEnd-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]