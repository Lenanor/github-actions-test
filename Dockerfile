# ---- BUILD STAGE ----
FROM eclipse-temurin:21-jdk-alpine AS builder
WORKDIR /app

# Kopiera Maven wrapper och config först (för caching)
COPY mvnw .
COPY .mvn .mvn
COPY pom.xml .

# Ge kör-rättigheter (viktigt i Linux-containrar)
RUN chmod +x mvnw

# Ladda ner dependencies i förväg (cacheas!)
RUN ./mvnw dependency:go-offline -B

# Kopiera resten av källkoden
COPY src ./src

# Bygg jar-filen
RUN ./mvnw clean package -DskipTests


# ---- RUNTIME STAGE ----
FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

# Kopiera endast jar:en från första lagret
COPY --from=builder /app/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]

