FROM eclipse-temurin:17-jdk-jammy

WORKDIR /app

# Copiamos el JAR generado por Maven al contenedor
COPY target/gestion-guias-0.0.1-SNAPSHOT.jar app.jar

# Exponemos el puerto de la aplicación
EXPOSE 8080

# Comando para ejecutar la aplicación
ENTRYPOINT ["java", "-jar", "app.jar"]