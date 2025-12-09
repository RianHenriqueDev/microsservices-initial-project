FROM maven:4.0.0-rc-5-amazoncorretto-25-debian AS build

# Primeiro define o diretório de trabalho
WORKDIR /app

# Copia o pom.xml primeiro (cache das dependências)
COPY pom.xml .

# Baixa dependências
RUN mvn dependency:go-offline -B

# Agora copia o código fonte
COPY src ./src

# Build
RUN mvn clean install -DskipTests

# --------------------------
# Stage 2 — Runtime
# --------------------------

FROM amazoncorretto:25

WORKDIR /app

COPY --from=build /app/target/service.notification-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8082

CMD ["java", "-jar", "app.jar"]
