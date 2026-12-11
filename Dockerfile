
FROM golang:1.27.4-bookworm AS builder

LABEL org.opencontainers.image.vendor="Harbormaster"
LABEL org.opencontainers.image.title="bankingongolang"
LABEL org.opencontainers.image.version="0.0.1"
LABEL com.harbormaster.blueprint="Golang"
LABEL com.harbormaster.model="Banking Industry Domain Model"
LABEL com.harbormaster.generated="2026-12-10"
#LABEL com.harbormaster.certification="08b80ea7-ad9f-4ab1-aa5a-673c697944e6"

WORKDIR /app

COPY bin/bankingongolang .

RUN chmod +x bankingongolang

EXPOSE 8080

ENTRYPOINT ["./bankingongolang"]