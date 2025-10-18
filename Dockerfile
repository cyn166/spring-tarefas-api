# ===== Stage 1: build =====
FROM maven:3.9-eclipse-temurin-21 AS builder
WORKDIR /app
COPY pom.xml .
RUN mvn -q -e -U -DskipTests dependency:go-offline
COPY src ./src
RUN mvn -q -DskipTests package

# ===== Stage 2: runtime =====
FROM eclipse-temurin:21-jre
WORKDIR /app
# (Opcional) timezone/locale
ENV TZ=UTC
# copia o jar final
COPY --from=builder /app/target/*.jar app.jar

# healthcheck simples (porta 8080)
HEALTHCHECK --interval=30s --timeout=3s --start-period=20s CMD curl -fs http://localhost:8080/actuator/health || exit 1

EXPOSE 8080
ENTRYPOINT ["java","-jar","/app/app.jar"]
