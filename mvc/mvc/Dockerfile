FROM eclipse-temurin:25-jre-alpine

# Cria e entra na pasta /app dentro do container
WORKDIR /app

# Copia o arquivo .jar que você gerou na pasta target para dentro do container
COPY target/*.jar app.jar

# Comando que inicia a API otimizando o Garbage Collector (G1GC) para trabalhar bem em containers
ENTRYPOINT ["java", "-XX:+UseG1GC", "-jar", "app.jar"]