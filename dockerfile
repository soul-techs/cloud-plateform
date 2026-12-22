# ============================================================================
# myriade-api — image Spring Boot multi-stage, non-root, JVM container-aware
# ============================================================================

# --- Stage 1 : build ---
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app

# Télécharger les dépendances (couche mise en cache si pom.xml inchangé)
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copier le code et builder (tests skippés : ils tournent en CI)
COPY src ./src
RUN mvn package -DskipTests

# --- Stage 2 : runtime ---
FROM eclipse-temurin:21-jre
WORKDIR /app



# Copier le JAR en tant que appuser
 COPY --from=build --chown=ubuntu:ubuntu\
  /app/target/myriade-0.0.1-SNAPSHOT.jar app.jar

# Basculer en utilisateur non-root (cohérent avec runAsUser: 1000)
USER ubuntu

EXPOSE 8000

# JVM container-aware : heap = 75% de la limite mémoire du pod.
# Options inline (pas de shell) -> SIGTERM transmis à la JVM -> arrêt propre.
ENTRYPOINT ["java", "-XX:MaxRAMPercentage=75.0", "-jar", "app.jar"]