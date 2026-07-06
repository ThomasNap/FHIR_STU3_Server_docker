# 🏥 HAPI FHIR JPA Server (DSTU3) — Complete Handleiding

Note: deze handleiding is door AI gegenereerd

Deze repository bevat een volledig werkende **HAPI FHIR JPA Server (DSTU3)** die je op je **eigen laptop** kunt draaien met Docker.  
Je hebt **geen technische achtergrond** nodig — volg gewoon de stappen.

---

# ⚡ QUICKSTART (voor beginners)

Volg deze 5 stappen en je hebt binnen 5 minuten een werkende FHIR‑server.

### 1. Installeer Docker Desktop
Download via: https://www.docker.com/products/docker-desktop/

Start Docker Desktop en laat het op de achtergrond draaien.

---

### 2. Download dit project
Je kunt dit project ontvangen als:

- ZIP‑bestand → uitpakken  
- Git repository → `git clone <repo-url>`

Zorg dat je een map hebt zoals:

```
C:\Users\<jij>\Downloads\fhir-org1
```

---

### 3. Open een terminal in de projectmap

Windows PowerShell:

```powershell
cd C:\Users\<jij>\Downloads\fhir-org1
```

macOS/Linux:

```bash
cd ~/Downloads/fhir-org1
```

---

### 4. Start de FHIR‑server

```bash
docker compose up -d
```

Docker start nu:

- een PostgreSQL database  
- een Tomcat server met de FHIR‑applicatie  

---

### 5. Test of de server werkt

Open in je browser:

```
http://localhost:8081/fhir/metadata?_format=json
```

Zie je JSON?  
Dan werkt je FHIR‑server.

---

# 🎯 Wat je nu kunt doen

### Een Patient POSTen:

```bash
curl -X POST ^
  -H "Content-Type: application/fhir+json" ^
  -d "{ \"resourceType\": \"Patient\", \"name\": [{ \"family\": \"Jansen\", \"given\": [\"Piet\"] }], \"gender\": \"male\" }" ^
  http://localhost:8081/fhir/Patient
```

### Een Patient ophalen:

```bash
curl http://localhost:8081/fhir/Patient/<id>?_format=json
```

---

# 🧱 Architectuur (diagram)

Hier is een simpel diagram dat laat zien hoe alles samenwerkt:

```
                ┌──────────────────────────┐
                │      JOUW COMPUTER       │
                │  (Windows / macOS / Linux)│
                └─────────────┬────────────┘
                              │
                              │ Docker Desktop
                              ▼
        ┌────────────────────────────────────────────────┐
        │                    Docker Compose               │
        └───────────────┬────────────────────────────────┘
                        │
        ┌───────────────┴───────────────┐
        │                               │
┌──────────────────┐          ┌────────────────────────┐
│   Tomcat Server   │          │     PostgreSQL DB      │
│  (HAPI FHIR JPA)  │◄────────►│   Persistente opslag    │
│  draait op poort  │          │   van FHIR-resources    │
│      8081         │          │   (Patients, etc.)      │
└──────────────────┘          └────────────────────────┘
```

---

# 📦 Wat zit er in dit project?

```
fhir-org1/
├── Dockerfile               → bouwt Tomcat + FHIR-app
├── docker-compose.yml       → start Tomcat + PostgreSQL
├── pom.xml                  → Maven configuratie
├── src/                     → Java code van de FHIR-server
└── README.md                → deze handleiding
```

---

# 🛠 Installatie & Gebruik (uitgebreid)

## 1. Vereisten
- Docker Desktop  
- (Optioneel) Maven als je de code wilt aanpassen  
- (Optioneel) VS Code voor ontwikkeling  

---

## 2. Project bouwen (alleen nodig als je code wijzigt)

```bash
mvn clean package
```

Dit maakt:

```
target/ROOT.war
```

---

## 3. Docker image bouwen

```bash
docker compose build
```

---

## 4. Server starten

```bash
docker compose up -d
```

---

## 5. Server stoppen

```bash
docker compose down
```

---

## 6. Server + database verwijderen (alle data weg)

```bash
docker compose down -v
```

---

# 💾 Persistente opslag

De database wordt opgeslagen in een Docker volume:

```
postgres_data:/var/lib/postgresql/data
```

Dit betekent:

- Data blijft bestaan als je de containers stopt  
- Data blijft bestaan na een reboot  
- Alleen `docker compose down -v` verwijdert alles  

---

# 👨‍💻 Ontwikkelen in VS Code

1. Open VS Code  
2. Klik **File → Open Folder**  
3. Selecteer de map `fhir-org1`  
4. Pas Java‑code aan in:

```
src/main/java/nl/thomas/org1/
```

5. Bouw opnieuw:

```bash
mvn clean package
docker compose build
docker compose up -d
```

---

# 🧩 Uitbreiden naar meerdere organisaties

Wil je meerdere FHIR‑servers draaien?

Bijvoorbeeld:

- org1 → poort 8081  
- org2 → poort 8082  
- org3 → poort 8083  

Dan maak je:

- een nieuwe map per organisatie  
- een eigen database‑naam  
- een eigen poortmapping  

Dit project is hier volledig op voorbereid.

---

# 🏁 Samenvatting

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