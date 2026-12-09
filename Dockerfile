
FROM mcr.microsoft.com/openjdk/jdk:21-ubuntu

LABEL org.opencontainers.image.vendor="Harbormaster"
LABEL org.opencontainers.image.title="cursorbankingservice"
LABEL org.opencontainers.image.version="0.0.1"
LABEL com.harbormaster.blueprint="Spring Boot 4.0"
LABEL com.harbormaster.model="Banking Industry Domain Model"
LABEL com.harbormaster.generated="2026-12-09"
#LABEL com.harbormaster.certification="59044eee-695b-4d2d-99e6-4a58bfa8c87f"

RUN groupadd --system spring && useradd --system --gid spring spring
USER spring:spring

ARG JAR_FILE_RELATIVE_LOCATION=.
ARG JAR_FILE=${JAR_FILE_RELATIVE_LOCATION}/*.jar

COPY ${JAR_FILE} app.jar

EXPOSE 8080

ENTRYPOINT ["java","-jar","/app.jar"]