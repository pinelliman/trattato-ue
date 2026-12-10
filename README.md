# Trattato sull'Unione Europea (TUE)

App Android semplice per leggere il Trattato sull'Unione europea: un articolo alla volta, con due frecce per passare a quello precedente e successivo. Grafica chiara e riposante (sfondo crema, carattere serif).

## Come aprirla

1. In Android Studio: **File → New → Project from Version Control** e incolla l'URL del repository
2. Attendi il sync Gradle, poi premi **Run ▶** con un emulatore o un dispositivo reale

## Struttura

- `app/src/main/java/com/example/trattatoue/MainActivity.kt` — schermata e navigazione
- `app/src/main/java/com/example/trattatoue/ArticoliParte1.kt` / `ArticoliParte2.kt` — testo italiano dei 55 articoli
- `app/src/main/res/layout/activity_main.xml` — layout della schermata

Nessuna dipendenza esterna: usa solo il framework Android (minSdk 24, targetSdk 34).
