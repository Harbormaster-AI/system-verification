
FROM golang:1.27.5-bookworm AS builder

LABEL org.opencontainers.image.vendor="Harbormaster"
LABEL org.opencontainers.image.title="bankingongolang"
LABEL org.opencontainers.image.version="0.0.1"
LABEL com.harbormaster.blueprint="Golang"
LABEL com.harbormaster.model="Banking Industry Domain Model"
LABEL com.harbormaster.generated="2026-12-13"
#LABEL com.harbormaster.certification="734d0408-930e-4896-8ba7-9118a881dee3"

WORKDIR /app

COPY bin/bankingongolang .

RUN chmod +x bankingongolang

EXPOSE 8080

ENTRYPOINT ["./bankingongolang"]