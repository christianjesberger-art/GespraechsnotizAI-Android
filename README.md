# GesprächsnotizAI für Android

Erstes natives Android-Grundgerüst für die eigenständige Android-App.

## Cloud-Build ohne Android Studio

Das Repository enthält einen GitHub Actions Workflow unter `.github/workflows/android-apk.yml`.
Nach dem Hochladen auf den Branch `main` startet der Build automatisch. Die APK erscheint anschließend
unter **Actions → Android APK → Artifacts**.

## Aktueller Stand

- Native Oberfläche mit Jetpack Compose
- Dunkles Design
- Navigation für Projekte, KI-Chat, Aufnahme und weitere Einstellungen
- GitHub Actions Workflow für den APK-Build

**Wichtig:** Dies ist zunächst ein funktionsfähiges UI-Grundgerüst. Lokales KI-Modell, echte Aufnahme,
Transkription, Sprechererkennung, Projektspeicher und Dokumentenerstellung werden schrittweise ergänzt.
