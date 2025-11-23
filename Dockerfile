# Etapa 1: Build com Maven
FROM maven:3.9.7-eclipse-temurin-21-alpine AS build

# Define o diretório de trabalho
WORKDIR /main

# Copia todos os arquivos do projeto Maven para dentro do container
COPY . .

# Executa o build da aplicação
RUN mvn clean package -DskipTests

FROM eclipse-temurin:21-jre-alpine
LABEL authors="José Alisson"

ARG URL
ARG USERNAME
ARG PASSWORD
ARG PATH_DIR
ARG KEY

ENV DATABASE_URL=${URL}
ENV DATABASE_USERNAME=${USERNAME}
ENV DATABASE_PASSWORD=${PASSWORD}
ENV PATH_DIR=${PATH_DIR}
ENV KEY=${KEY}

EXPOSE 8080

WORKDIR /main

COPY --from=build /main/target/*.jar app.jar

CMD ["java", "-jar", "app.jar"]
