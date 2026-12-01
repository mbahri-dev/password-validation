# Password Validation

Ein Java-Maven-Projekt zur Passwortvalidierung und
Passwortgenerierung, entwickelt mit Test-Driven
Development (TDD) und JUnit 6.

[![Java CI with Maven](https://github.com/mbahri-dev/password-validation/actions/workflows/ci.yml/badge.svg?branch=main)](https://github.com/mbahri-dev/password-validation/actions/workflows/ci.yml)

## Passwort-Policy

- Mindestens 8 Zeichen
- Mindestens eine Ziffer (0-9)
- Groß- und Kleinbuchstaben müssen vorkommen
- Nicht in einer Liste häufiger oder schwacher Passwörter enthalten
- Mindestens ein erlaubtes Sonderzeichen
- Erlaubte Sonderzeichen: !@#$%^&*?_-+

## Voraussetzungen

- Java 21 oder höher zur Programmausführung
- JDK 27 und Maven für die Entwicklungsumgebung

## Build

```bash
mvn clean verify
```

## Tests

```bash
mvn test
```

## JAR-Datei erstellen

```bash
mvn package
```

Die JAR-Datei befindet sich anschließend im Ordner `target/`.

## Programm starten

```bash
java -cp target/password-validation-1.0.0.jar org.example.Main
```

## Beispiel-Aufrufe

### Gültiges Passwort

```text
Passwort eingeben: Abcdef1g!
Das Passwort erfüllt alle Kriterien"
```

### Ungültiges Passwort

```text
Passwort eingeben: abc
Das Passwort erfüllt nicht alle Kriterien:"
- Passwort ist zu kurz.
- Mindestens eine Ziffer fehlt.
- Mindestens ein Großbuchstabe fehlt.
- Mindestens ein Sonderzeichen fehlt.

Passwortvorschlag: K7!xm2Bp9aQ4

Versuche es erneut.
```

## Umgesetzte Bonusaufgaben

- Sonderzeichenprüfung
- Passwort-Generator mit SecureRandom
- Detaillierte Fehlermeldungen mit ValidationResult
- CLI-Tool mit Scanner
- Manuelles Kompilieren mit javac

Das CLI-Tool ermöglicht unbegrenzte Wiederholungsversuche
bei ungültigen Passwörtern und generiert automatisch
einen gültigen Passwortvorschlag.