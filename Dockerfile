FROM eclipse-temurin:17-jre
RUN groupadd --system spring && useradd --system --gid spring spring
USER spring:spring
COPY *.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","/app.jar"]
