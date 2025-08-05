#start with a base image that has Java installed
FROM openjdk:17-jdk-slim

#Information about the maintainer of the image
MAINTAINER teshbytes.com

#add the application's jar to the container
#COPY the jar file from the target directory to the root of the container
COPY target/accounts-0.0.1-SNAPSHOT.jar accounts-0.0.1-SNAPSHOT.jar

#Execute the jar file when the container starts
ENTRYPOINT ["java", "-jar", "accounts-0.0.1-SNAPSHOT.jar"]