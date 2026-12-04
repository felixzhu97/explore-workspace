# Build context: the workspace root, e.g. `docker build -f Sources/iam/server/Dockerfile .`

# Frontend: console (Angular) → iam/server/src/main/resources/static
# npm-global pnpm: corepack+pnpm@11 on Node 20 failed with
# ERR_UNKNOWN_BUILTIN_MODULE during install on Render's builders.
FROM node:24-alpine AS frontend
WORKDIR /app

RUN npm install -g pnpm@11.8.0

COPY package.json pnpm-lock.yaml pnpm-workspace.yaml ./
COPY scripts/plugin/package.json scripts/plugin/
COPY Sources/iam/console/package.json Sources/iam/console/
RUN pnpm install --frozen-lockfile --filter iam-console

COPY Sources/iam/console Sources/iam/console
RUN pnpm --filter iam-console run build

# Backend: Spring Boot jar (static assets already built)
FROM eclipse-temurin:25-jdk-alpine AS build
WORKDIR /app

COPY . .
COPY --from=frontend /app/Sources/iam/server/src/main/resources/static Sources/iam/server/src/main/resources/static
RUN chmod +x gradlew && ./gradlew :iam-server:bootJar --no-daemon

# Runtime
FROM eclipse-temurin:25-jre-alpine

RUN addgroup -g 1001 -S appgroup \
  && adduser -u 1001 -S appuser -G appgroup

WORKDIR /app

COPY --from=build --chown=appuser:appgroup /app/Sources/iam/server/build/libs/app.jar app.jar
RUN mkdir -p /app/data && chown appuser:appgroup /app/data

USER appuser
ENV SPRING_PROFILES_ACTIVE=prod
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
