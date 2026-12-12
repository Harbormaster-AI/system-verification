
FROM golang:1.27.4-bookworm AS builder

LABEL org.opencontainers.image.vendor="Harbormaster"
LABEL org.opencontainers.image.title="bankingongolang"
LABEL org.opencontainers.image.version="0.0.1"
LABEL com.harbormaster.blueprint="Golang"
LABEL com.harbormaster.model="Banking Industry Domain Model"
LABEL com.harbormaster.generated="2026-12-11"
#LABEL com.harbormaster.certification="ff1ec0f5-d45d-47ba-8039-cc5fb7684f16"

WORKDIR /app

COPY bin/bankingongolang .

RUN chmod +x bankingongolang

EXPOSE 8080

ENTRYPOINT ["./bankingongolang"]