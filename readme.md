# HAPI FHIR DSTU3 Server

Deze repository bevat een HAPI FHIR DSTU3 server als Java webapplicatie (`war`) met een Dockerfile voor deployment op Tomcat.

De vorige README beschreef een `docker-compose.yml`, PostgreSQL-container en projectstructuur die niet in deze repository aanwezig zijn. Deze handleiding sluit nu aan op de bestanden die hier daadwerkelijk in versiebeheer staan.

## Inhoud

```text
.
├── Dockerfile
├── pom.xml
├── readme.md
└── src/
    ├── main/java/nl/fhir/server/
    ├── main/resources/hapi.properties
    └── main/webapp/WEB-INF/web.xml
```

## Techniek

- Java webapp verpakt als `war`
- HAPI FHIR DSTU3
- Tomcat 9
- PostgreSQL als database
- Maven voor build

## Vereisten

- Java 8 of hoger voor lokale Maven-builds
- Maven 3.8+ als je lokaal wilt bouwen
- Docker als je de container wilt bouwen en draaien
- Een PostgreSQL-instance die vanaf de applicatie bereikbaar is als host `postgres` op poort `5432`

## Lokaal bouwen

```bash
mvn clean package
```

Dit produceert een war-bestand in `target/`, normaal gesproken `target/fhir-server-1.0.0.war`.

## Docker-image bouwen

```bash
docker build -t fhir-stu3-server .
```

De Dockerfile bouwt eerst de war met Maven en deployt die daarna als `ROOT.war` in Tomcat.

## Runtime-configuratie

De applicatie gebruikt deze environment variables voor de databaseverbinding:

- `FHIR_DB_NAME`
- `FHIR_DB_USER`
- `FHIR_DB_PASS`

Als `FHIR_DB_NAME` ontbreekt, valt de server terug op `fhir_server`.

De JDBC-hostnaam staat in de code vast op `postgres`. Als je Docker gebruikt, moet de container dus een PostgreSQL-service met die hostnaam kunnen bereiken, bijvoorbeeld via een gedeeld Docker-netwerk of een aparte compose-setup buiten deze repository.

## Container starten

Een voorbeeld met een bestaande PostgreSQL-service op hetzelfde Docker-netwerk:

```bash
docker run --rm -p 8080:8080 \
  -e FHIR_DB_NAME=fhir_server \
  -e FHIR_DB_USER=fhir \
  -e FHIR_DB_PASS=fhir \
  --network jouw-netwerk \
  fhir-stu3-server
```

## Endpoint testen

Na het starten is de metadata-endpoint bereikbaar op:

```text
http://localhost:8080/fhir/metadata?_format=json
```

## Ontwikkelen

De Java-code staat in:

```text
src/main/java/nl/fhir/server/
```

Na wijzigingen kun je opnieuw bouwen met:

```bash
mvn clean package
```

## Opmerking

Deze repository bevat op dit moment geen `docker-compose.yml`, geen meegeleverde PostgreSQL-configuratie en geen provisioning voor meerdere organisaties. Als je dat wilt toevoegen, dan moet dat expliciet als aparte infrastructuur in de repo worden opgenomen.

Met dit project kun je:

- een volledige FHIR‑server draaien op je eigen laptop  
- zonder Java, Tomcat of PostgreSQL te installeren  
- FHIR‑resources testen en opslaan  
- de server uitbreiden of aanpassen  
- meerdere organisaties ondersteunen  

Het enige wat je nodig hebt is:

- Docker Desktop  
- deze projectmap  
- een terminal  

En je bent klaar om met FHIR te werken.

---

# 📄 Licentie

Interne documentatie — bedoeld voor ontwikkelaars binnen het project.