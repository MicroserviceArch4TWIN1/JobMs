FROM eclipse-temurin:17
COPY target/*.jar job.jar
EXPOSE 8083
ENTRYPOINT ["java","-jar","job.jar"]
