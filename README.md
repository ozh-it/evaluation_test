# Read me
In questo file sono riportati alcuni accorgimenti, scelte tecniche 
e relative motivazioni, in modo da avere un'overview generale
sulla struttura del progetto e del perche' di alcuni costrutti/scelte fatte.

## Spring Reactive (Webflux lib)
L'intera applicazione e' sviluppata in maniera reattiva non bloccante.
Nei controller vengono ritorni direttamente i Mono o Flux, non servono i 
RestEntity in questo caso, essendo che non dobbiamo modificare esplicitamente 
lo status o valori di header.

## Swagger
http://localhost:8080/webjars/swagger-ui/index.html

## Log
Si potrebbe usare logbook per loggare request e response di ogni chiamata.

## Git
solo main

## Dto/Mapping
Mappiamo solo il necessario nei dto, il resto viene ignorato volutamente.

## Security
non era richiesta, tutte le API sono libere

## Date formatting
Tutte le date sono formattate automaticamente in "YYYY-MM-DD", essendo il formato predefinito per LocalDate.

## Properties
Viene utilizzato solo profilo di default, di conseguenza tutte le properties sono
riportate nel file application.yaml, senza l'utilizzo di eventuali application-{env}.yaml.

## Cahe/db
viene utilizzata la cache per il mantenimento dei dati
ovviamente in manienra non persistente, come ottimizzazione
dei calcoli (manteniamo in cache per un certo periodo, 
recuperando direttamente il risultato senza ricalcolo).
Qui viene utilizzata la cache in memory di Spring, si potrebbe usare un redis in un caso reale. 

## Test
XXXXXX

## Client
autogenerazione con openApi

## Task 1
AsteroidsPathController.java

## Task 2
AirportsAndStationsController

