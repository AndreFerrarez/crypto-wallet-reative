# Usa uma imagem leve do Java 17
FROM eclipse-temurin:17-jdk-alpine

# Cria uma pasta para o app
WORKDIR /app

# Copia o arquivo compilado (JAR) para dentro do container
COPY target/*.jar app.jar

# Expõe a porta 8080
EXPOSE 8080

# Comando para rodar o app
ENTRYPOINT ["java", "-jar", "app.jar"]