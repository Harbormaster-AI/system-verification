
FROM golang:1.27.4-bookworm AS builder

LABEL org.opencontainers.image.vendor="Harbormaster"
LABEL org.opencontainers.image.title="insuranceongolang"
LABEL org.opencontainers.image.version="0.0.1"
LABEL com.harbormaster.blueprint="Golang"
LABEL com.harbormaster.model="Insurance Industry Domain Model"
LABEL com.harbormaster.generated="2026-12-09"
#LABEL com.harbormaster.certification="2ca992aa-9294-4170-bad2-9fe474bb65ad"

WORKDIR /app

COPY bin/insuranceongolang .

RUN chmod +x insuranceongolang

EXPOSE 8080

ENTRYPOINT ["./insuranceongolang"]