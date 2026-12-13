
FROM golang:1.27.5-bookworm AS builder

LABEL org.opencontainers.image.vendor="Harbormaster"
LABEL org.opencontainers.image.title="insuranceongolang"
LABEL org.opencontainers.image.version="0.0.1"
LABEL com.harbormaster.blueprint="Golang"
LABEL com.harbormaster.model="Insurance Industry Domain Model"
LABEL com.harbormaster.generated="2026-12-13"
#LABEL com.harbormaster.certification="512c87e3-ca88-4394-80ed-359f4dacea8e"

WORKDIR /app

COPY bin/insuranceongolang .

RUN chmod +x insuranceongolang

EXPOSE 8080

ENTRYPOINT ["./insuranceongolang"]