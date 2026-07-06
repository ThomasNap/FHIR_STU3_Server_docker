FROM maven:3.8.1-openjdk-11 AS build
WORKDIR /app
COPY . .
RUN mvn -e -DskipTests package

FROM tomcat:9.0-jdk11

# Config mount location
RUN mkdir /config

# Load HAPI config at startup
ENV CATALINA_OPTS="-Dhapi.fhir.config=/config/application.yaml"

COPY --from=build /app/target/fhir-server-1.0.0.war /usr/local/tomcat/webapps/ROOT.war

EXPOSE 8080
CMD ["catalina.sh", "run"]
