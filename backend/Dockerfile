# ---- Etapa 1: compilar ----
FROM eclipse-temurin:21-jdk AS compilacion
WORKDIR /app
# Se copia primero lo que cambia poco (wrapper y pom) para aprovechar la caché de capas de Docker.
COPY .mvn .mvn
COPY mvnw pom.xml ./
RUN chmod +x mvnw && ./mvnw -q dependency:go-offline
COPY src src
RUN ./mvnw -q -DskipTests package

# ---- Etapa 2: imagen final, liviana, sin compilador ----
FROM eclipse-temurin:21-jre
WORKDIR /app
# Usuario sin privilegios: si alguien compromete la app, no es root dentro del contenedor.
RUN useradd --system --create-home pulso
COPY --from=compilacion /app/target/pulso-backend-*.jar app.jar
USER pulso
EXPOSE 8080
ENTRYPOINT ["java", "-XX:MaxRAMPercentage=75", "-jar", "app.jar"]
