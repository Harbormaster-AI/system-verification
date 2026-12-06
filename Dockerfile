
FROM golang:1.27.4-bookworm AS builder

LABEL org.opencontainers.image.vendor="Harbormaster"
LABEL org.opencontainers.image.title=""
LABEL org.opencontainers.image.version=""
LABEL com.harbormaster.blueprint="Golang"
LABEL com.harbormaster.model="Banking Industry Domain Model"
LABEL com.harbormaster.generated="2026-12-05"
#LABEL com.harbormaster.certification="da5f07d3-14fd-4dd5-9e6a-071cc2e3fddc"

WORKDIR /app

COPY bin/assigned .

RUN chmod +x assigned

EXPOSE 8080

ENTRYPOINT ["./assigned"]