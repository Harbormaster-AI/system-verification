FROM mcr.microsoft.com/openjdk/jdk:17-ubuntu

LABEL org.opencontainers.image.vendor="Harbormaster"
LABEL org.opencontainers.image.title="fraud detection api"
LABEL org.opencontainers.image.version="0.0.1"
LABEL com.harbormaster.blueprint="Spring Boot 3.5"
LABEL com.harbormaster.model="Fraud Detection"
LABEL com.harbormaster.generated="2026-12-10"
#LABEL com.harbormaster.certification="e267a700-3915-47ab-8097-4fde9ef07216"

RUN groupadd --system spring && useradd --system --gid spring spring
USER spring:spring

ARG JAR_FILE_RELATIVE_LOCATION=.
ARG JAR_FILE=${JAR_FILE_RELATIVE_LOCATION}/*.jar

COPY ${JAR_FILE} app.jar

EXPOSE 8080

ENTRYPOINT ["java","-jar","/app.jar"]