
FROM node:22-alpine

LABEL org.opencontainers.image.vendor="Harbormaster"
LABEL org.opencontainers.image.title="recruitmentgraphql"
LABEL org.opencontainers.image.version="0.0.1"
LABEL com.harbormaster.blueprint="Apollo GraphQL"
LABEL com.harbormaster.model="Recruitment Industry Domain Model"
LABEL com.harbormaster.generated="2026-12-07"
#LABEL com.harbormaster.certification="d1e9912a-cd29-4910-835e-24fe482246dc"

WORKDIR /app

COPY package*.json ./

RUN npm ci --omit=dev

COPY dist ./dist

EXPOSE 4000 8080

CMD ["node", "dist/server.js"]