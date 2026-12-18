FROM eclipse-temurin:25-jdk AS build
WORKDIR /app

# Copy gradle executable files first
COPY gradlew /app/
COPY gradle /app/gradle
COPY gradlew build.gradle settings.gradle /app/

# Ensure the script has execution permissions (fixes Mac/Windows line ending bugs)
RUN chmod +x ./gradlew

# Copy source code
COPY src /app/src

# Build using the wrapper instead of global gradle
# Exclude test
RUN ./gradlew bootJar -x test --no-daemon

# --- ETAPA 2: Imagen de Producción ---
# Usamos una imagen de Eclipse Temurin mucho más ligera y segura (solo JRE)
FROM eclipse-temurin:25-jre

WORKDIR /app

# Copiamos el archivo JAR generado en la etapa anterior
COPY --from=build /app/build/libs/*-SNAPSHOT.jar app.jar

# Exponemos el puerto estándar donde corre Spring Boot
EXPOSE 8081

# Comando para ejecutar la aplicación al iniciar el contenedor
ENTRYPOINT ["java", "-jar", "app.jar"]