# Demo Instagram Clone - Compose Multiplatform

Applicazione **Kotlin Multiplatform** con UI **Compose** per Android e iOS che replica le schermate principali di Instagram: stories, feed con post, like e preview dei commenti. Il progetto è pronto per essere aperto in Android Studio o configurato con Xcode tramite il target iOS generato da Compose Multiplatform.

## Requisiti
- JDK 17+
- Gradle 8.14+ (puoi generare il wrapper con `gradle wrapper`)
- Android Studio Iguana/Koala o IntelliJ con supporto Compose Multiplatform
- Xcode 15+ per compilare e provare l'app iOS

## Avvio rapido

### Android
```bash
gradle :composeApp:assembleDebug
gradle :composeApp:installDebug # con un device/emulatore connesso
```
Apri l'app "InstagramClone" sul dispositivo.

### iOS (anteprima simulator)
```bash
gradle :composeApp:uikitDeployDebug
```
Il task avvierà l'app sul simulatore configurato. Puoi anche aprire il progetto generato in `composeApp/build/uikit` con Xcode per personalizzare bundle e provisioning.

### Desktop (Linux/macOS/Windows)
```bash
gradle :composeApp:run
```
In ambienti headless (come questo container) usa il rendering software e imposta un timeout di uscita automatica:
```bash
SKIKO_RENDER_API=SOFTWARE AUTO_CLOSE_MS=5000 xvfb-run -a gradle :composeApp:run
```
`AUTO_CLOSE_MS` chiude la finestra dopo il numero di millisecondi indicato, così i log del task si liberano senza dover interagire con la UI.

## Struttura del codice
- `composeApp/src/commonMain` — UI condivisa (schermate, modelli e dati fittizi del feed).
- `composeApp/src/androidMain` — `MainActivity` Android che ospita la UI Compose.
- `composeApp/src/iosMain` — entrypoint `MainViewController` per l'app iOS basata su UIKit.
- `docs/GIT_FLOW.md` — linee guida per Git Flow già presenti nel repository.

## Funzionalità incluse
- Barra superiore con azioni rapide (like, messaggi).
- Carousel stories con indicatore grafico.
- Feed con card dei post: autore, pulsante follow, like toggle, conteggio like, caption e preview commenti.
- Barra di navigazione inferiore semplificata.

## Prossimi passi suggeriti
- Integrare caricamento immagini reali (es. Coil su Android e Kamel su iOS) usando l'`imageUrl` presente nei mock.
- Aggiungere navigazione verso schermate dedicate a commenti, profilo e messaggistica.
- Collegare l'app a un backend reale o a un DB locale per persistenza e autenticazione.
