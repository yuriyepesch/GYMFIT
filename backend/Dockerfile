FROM maven:3.10.2-eclipse-temurin-25-noble AS build

WORKDIR /app

COPY pom.xml .
COPY src ./src

RUN mvn clean package -DskipTests

FROM eclipse-temurin:25-jre-noble

WORKDIR /app

COPY --from=build /app/target/gymfit-jdbc-1.0-SNAPSHOT.war app.war

EXPOSE 8080

CMD ["java", "-jar", "app.war"]
