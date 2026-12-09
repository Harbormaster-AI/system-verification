
FROM golang:1.27.4-bookworm AS builder

LABEL org.opencontainers.image.vendor="Harbormaster"
LABEL org.opencontainers.image.title="insuranceongolang"
LABEL org.opencontainers.image.version="0.0.1"
LABEL com.harbormaster.blueprint="Golang"
LABEL com.harbormaster.model="Insurance Industry Domain Model"
LABEL com.harbormaster.generated="2026-12-09"
#LABEL com.harbormaster.certification="80368484-dea7-4cce-a119-ef1e441d5c43"

WORKDIR /app

COPY bin/insuranceongolang .

RUN chmod +x insuranceongolang

EXPOSE 8080

ENTRYPOINT ["./insuranceongolang"]