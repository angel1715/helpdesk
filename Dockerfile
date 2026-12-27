# Etapa 1: compilar, con el JDK
FROM eclipse-temurin:25-jdk AS build
WORKDIR /app
COPY . .
# Quita los saltos de línea de Windows del script de Maven
RUN sed -i 's/\r$//' mvnw
# Genera el .jar; las pruebas se ejecutan aparte
RUN sh mvnw -q package -DskipTests

# Etapa 2: ejecutar, solo con lo necesario (imagen más pequeña)
FROM eclipse-temurin:25-jre
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
CMD ["java", "-jar", "app.jar"]