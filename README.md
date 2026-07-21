# Home Hub
Home Hub è un'applicazione Android pensata per essere eseguita su un tablet domestico sempre acceso e accessibile tramite browser da qualsiasi altro dispositivo (non solo Android) presente nella stessa rete locale (il collegamento può avvenire tramite indirizzo IP del dispositivo che ospita l'applicazione oppure, se configurato all'interno della rete domestica, tramite hostname personalizzato).

L'obiettivo è creare un hub centralizzato per la gestione di attività quotidiane, condiviso tra i componenti della famiglia e accessibile tramite smartphone, oltre che tramite il tablet stesso; nella prima versione del prodotto l'app sarà suddivisa in 4 moduli, ognuno con le proprie funzionalità:
- myTasks: un calendario di eventi con notifiche;
- myLists: un contenitore di "liste" di ogni tipo (lista spesa, lista invitati, ecc);
- myNotes: un bacheca di "note" per condividere informazioni quotidiane o archiviarne altre;
- mySpace: un contenitore di file suddiviso per categorie (dove condividere e conservare img, pdf e qualsiasi altro doc rilevante)

Successivamente verranno aggiunte le seguenti funzionalità:
- Assistente AI (con supporto vocale) per la consultazione dei post-it, delle attività, della lista della spesa e per l'ottenimento di statistiche e riepiloghi personalizzati.

---

## Obiettivo del progetto
L'app nasce per uso domestico personale, partendo dal presupposto che il tablet rimanga sempre acceso e con l'app attiva.
Il tablet svolge sia il ruolo di server che di client, ospitando contemporaneamente:
- Backend
- Frontend
- Database

Gli smartphone o qualsiasi altro dispositivo presente nella stessa rete locale possono collegarsi tramite browser al dispositivo che ospita l'applicazione, utilizzando il relativo indirizzo IP o un hostname configurato nella rete domestica.

Questo approccio consente a tutti i membri della famiglia di accedere alle stesse informazioni e funzionalità, non soltanto tramite il tablet esposto in casa, ma anche tramite PC o smartphone, eliminando completamente la necessità di:
- Cloud
- Hosting esterni
- Server dedicati
- Costi di infrastruttura

L'accesso remoto può essere ottenuto utilizzando soluzioni VPN mesh (ad esempio Tailscale), permettendo la connessione anche ai dispositivi al di fuori della rete domestica, senza esporre servizi su Internet.

---

## Architettura
L'app è composta da tre livelli principali:

```
Angular Frontend
        ↓
NanoHTTPD API Server
        ↓
SQLite Database
```

### Frontend
- Angular
- UI responsive
- Accessibile da tablet e smartphone
- Asset Angular serviti direttamente dall'app Android

### Backend
- Kotlin
- NanoHTTPD embedded
- API REST locali
- Nessuna dipendenza da server esterni

NanoHTTPD è stato scelto perché offre un server HTTP integrato leggero e compatibile con Android, consentendo di ospitare API REST e frontend direttamente sul tablet senza richiedere server esterni, servizi cloud o infrastrutture dedicate.

### Database
- SQLite locale
- Persistenza completamente offline
- Seed iniziale dei dati
- Struttura predisposta per future migrazioni

SQLite è stato scelto perché rappresenta la soluzione di persistenza locale nativa per Android; è molto leggero e consente di conservare tutti i dati direttamente sul dispositivo, anche in assenza di connettività, senza dipendere da database esterni.

---

## Struttura del progetto

```
├── apiRoutes
├── controllers
├── services
├── repositories
├── database
├── models
├── utils

├── MainActivity.kt
├── MyServer.kt
└── MyApp.kt
```

#### Routes
Gestione del routing HTTP.

#### Controllers
Parsing delle richieste e costruzione delle risposte.

#### Services
Logica dell'applicazione.

#### Repositories
Accesso ai dati e interazione con SQLite.

#### Database
Configurazione del database, creazione delle tabelle e seeding iniziale.

---

## First Milestone
- Android host application
- Embedded NanoHTTPD server
- Angular frontend integration (proof of concept)
- SQLite persistence integration (proof of concept)
- Layered backend architecture
- Local network access
- Dedicated display mode (Fullscreen + Keep-screen-on)
- End-to-end backend flow validation (Route → Controller → Service → Repository → SQLite)

---
