#Uses Java 21 as the base image
FROM openjdk:21-jdk

# Copies the app JAR file to the container
COPY target/Docker-0.0.1-SNAPSHOT.jar /app/demo.jar

# Sets the working directory to /app
WORKDIR /app


# Exposes the port 8080
EXPOSE 8080

# Runs the JAR file when the container is started
CMD ["java","-jar", "/app/demo.jar"]