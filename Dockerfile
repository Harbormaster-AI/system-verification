
FROM golang:1.27.5-bookworm AS builder

LABEL org.opencontainers.image.vendor="Harbormaster"
LABEL org.opencontainers.image.title="insuranceongolang"
LABEL org.opencontainers.image.version="0.0.1"
LABEL com.harbormaster.blueprint="Golang"
LABEL com.harbormaster.model="Insurance Industry Domain Model"
LABEL com.harbormaster.generated="2026-12-13"
#LABEL com.harbormaster.certification="8642ec08-906a-49ad-9c8e-0b6ac5a81e17"

WORKDIR /app

COPY bin/insuranceongolang .

RUN chmod +x insuranceongolang

EXPOSE 8080

ENTRYPOINT ["./insuranceongolang"]