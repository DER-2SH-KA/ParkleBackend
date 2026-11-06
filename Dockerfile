FROM eclipse-temurin:21-jdk-alpine-3.22 AS builder

# Копирование и настройка инструмент сборки.
COPY .mvn/ .mvn/
COPY mvnw .
RUN ["chmod", "+x", "mvnw"]

# Копирование файла конфигурации и загрузка зависимостей.
COPY pom.xml .
RUN ["./mvnw", "dependency:go-offline"]

# Копирование кода прокта.
COPY src/ src/

FROM builder AS package
RUN ["./mvnw", "clean", "package", "-DskipTests"]

FROM eclipse-temurin:21-jre-alpine-3.22 AS prod
COPY --from=package /target/*.jar ./app.jar

ENTRYPOINT ["java", "-Xms32m", "-Xmx100m",\
"-XX:MaxMetaspaceSize=140m", "-Xss512k", "-XX:ReservedCodeCacheSize=64m",\
"-XX:+UseSerialGC", "-jar", "/app.jar"]