# Используем официальный образ Java 21
FROM eclipse-temurin:21-jdk-alpine AS builder

# Рабочая директория
WORKDIR /app

# Копируем Maven wrapper
COPY mvnw .
COPY .mvn .mvn
COPY pom.xml .

# Делаем mvnw исполняемым
RUN chmod +x mvnw

# Скачиваем зависимости
RUN ./mvnw dependency:go-offline -B

# Копируем исходный код
COPY src src

# Собираем приложение
RUN ./mvnw clean package -DskipTests

# Второй этап - создаем легкий образ
FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

# Копируем собранный JAR из первого этапа
COPY --from=builder /app/target/*.jar app.jar

# Открываем порт
EXPOSE 8080

# Запускаем приложение
ENTRYPOINT ["java", "-jar", "app.jar"]
