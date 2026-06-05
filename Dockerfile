# =========================================================
# ETAPA 1 — Compilar biblioteca dinámica en C
# =========================================================
FROM eclipse-temurin:21-jdk AS native-builder

RUN apt-get update && \
    apt-get install -y gcc binutils && \
    rm -rf /var/lib/apt/lists/*

WORKDIR /native

COPY native/horas.h .
COPY native/horas.c .

RUN gcc -shared -fPIC -O2 -o libhoras.so horas.c

RUN echo "=== TABLA DE SIMBOLOS ===" && \
    nm -D libhoras.so | grep " T "


# =========================================================
# ETAPA 2 — Compilar Spring Boot
# =========================================================
FROM maven:3.9-eclipse-temurin-21 AS java-builder

WORKDIR /app

COPY pom.xml .
COPY .mvn .mvn
COPY mvnw .

RUN chmod +x mvnw

RUN ./mvnw dependency:go-offline -q

COPY src ./src

RUN ./mvnw clean package -DskipTests -q


# =========================================================
# ETAPA 3 — Imagen final
# =========================================================
FROM eclipse-temurin:21-jre

COPY --from=native-builder /native/libhoras.so /usr/local/lib/libhoras.so

RUN ldconfig

COPY --from=java-builder /app/target/*.jar /app/app.jar

EXPOSE 8080

ENTRYPOINT ["java", \
"-Djna.library.path=/usr/local/lib", \
"-jar", "/app/app.jar"]
