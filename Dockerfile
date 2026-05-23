# 1. ADIM: Projeyi derlemek için Maven ve Java 17 kullanıyoruz
FROM maven:3.8.5-openjdk-17 AS build
WORKDIR /app

# Maven konfigürasyonunu ve kaynak kodları kopyalıyoruz
COPY pom.xml .
COPY src ./src

# Projeyi paketliyoruz (Testleri atlayarak hızlı derleme yapıyoruz)
RUN mvn clean package -DskipTests

# 2. ADIM: Sadece derlenmiş jar dosyasını çalıştırmak için hafif bir JDK imajı kullanıyoruz
FROM openjdk:17-jdk-slim
WORKDIR /app

# İlk adımdan derlenen jar dosyasını kopyalıyoruz
COPY --from=build /app/target/yesilsehir-0.0.1-SNAPSHOT.jar app.jar

# Uygulamanın çalışacağı portu belirtiyoruz
EXPOSE 8080

# Uygulamayı başlatıyoruz
ENTRYPOINT ["java", "-jar", "app.jar"]
