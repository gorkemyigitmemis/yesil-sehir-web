# 1. ADIM: Projeyi derlemek için Temurin tabanlı Maven imajı kullanıyoruz
FROM maven:3.8.6-eclipse-temurin-17 AS build
WORKDIR /app

# Maven konfigürasyonunu ve kaynak kodları kopyalıyoruz
COPY pom.xml .
COPY src ./src

# Projeyi paketliyoruz (Testleri atlayarak hızlı derleme yapıyoruz)
RUN mvn clean package -DskipTests

# 2. ADIM: Çalıştırmak için hafif ve güncel Eclipse Temurin JRE imajı kullanıyoruz
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app

# İlk adımdan derlenen jar dosyasını kopyalıyoruz
COPY --from=build /app/target/yesilsehir-0.0.1-SNAPSHOT.jar app.jar

# Uygulamanın çalışacağı portu belirtiyoruz
EXPOSE 8080

# Uygulamayı başlatıyoruz:
# -Xmx300m: Render'ın 512MB RAM kısıtlamasına uyum sağlamak için heap limitini 300MB yapıyoruz.
# -Dserver.port=${PORT:-8080}: Render ortam değişkenindeki portu kullanmasını sağlıyoruz (varsayılan 8080).
ENTRYPOINT ["sh", "-c", "java -Xmx300m -Dserver.port=${PORT:-8080} -jar app.jar"]
