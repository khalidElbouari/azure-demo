# =========================
# 1. Build stage
# =========================
FROM maven:3.9.6-eclipse-temurin-17 AS build

WORKDIR /app

# Copier les fichiers Maven
COPY pom.xml .
COPY .mvn .mvn
COPY mvnw mvnw
COPY mvnw.cmd mvnw.cmd

# Télécharger les dépendances (cache Docker)
RUN mvn dependency:go-offline

# Copier le code source
COPY src src

# Build de l'application
RUN mvn clean package -DskipTests


# =========================
# 2. Runtime stage
# =========================
FROM eclipse-temurin:17-jre

WORKDIR /app

# Copier le JAR depuis l'étape précédente
COPY --from=build /app/target/*.jar app.jar

# Exposer le port Spring Boot (par défaut 8080)
EXPOSE 8080

# Lancer l'application
ENTRYPOINT ["java", "-jar", "app.jar"]
