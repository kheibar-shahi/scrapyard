# Scrapyard – skraphandler-system i Java med MySQL

Konsollapp som leser kjøretøy fra en tekstfil, lagrer dem i MySQL og lar deg søke i dem. Laget som eksamensøving i PGR112 Objektorientert programmering.

## Funksjonalitet

- **Del 1 – import:** `DBImporter` leser `files/vehicles.txt` og skriver kjøretøyene til databasen
- **Del 2 – meny:**
  1. Se alle kjøretøy
  2. Se total drivstoffmengde i fossile biler
  3. Se alle kjørbare kjøretøy
  4. Søk etter kjøretøy etter skraphandlersted

## Design

```
Vehicle (abstract)
├── FossilCar
├── ElectricCar
└── Motorcycle
```

`DBProvider` lager tilkoblingen (`MysqlDataSource`) fra `files/scrapyard.properties`. `FileHandler` og `DBImporter` står for innlesingen.

## Teknologi

Java · JDBC · MySQL 8 · arv og polymorfi · properties-fil for tilkoblingen

## Kjør lokalt

1. Kjør `files/scrapyard.sql` i MySQL.
2. Fyll inn passordet ditt i `files/scrapyard.properties`.
3. Kjør fra prosjektroten:

```bash
javac -d out -cp "lib/*" src/*.java
java -cp "out:lib/*" Main
```
