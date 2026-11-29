# Plan: PET-142 – Ungültige Besuchstermine verhindern

*Referenzplan: mit Claude Opus 5.5 im Plan Mode erstellt und anhand der Fachbereichs-Karte geschärft. Nichts ist umgesetzt.*

## Bestätigte Regeln

1. Ein Datum ist erforderlich.
2. Besuche vor dem heutigen Serverdatum werden abgelehnt; heute ist erlaubt.
3. Sonntage werden abgelehnt.
4. Dasselbe Tier kann am selben Tag nicht zweimal gebucht werden.
5. Höchstens 10 Besuche pro Tag für die gesamte Praxis.
6. Notfälle (Beschreibung beginnt mit „NOTFALL", Groß-/Kleinschreibung egal, führende Leerzeichen ignoriert) sind **nur vom Tageslimit** ausgenommen. Alle anderen Regeln gelten auch für sie.

Geprüft wird nur beim Anlegen neuer Besuche.

## Befund im Code

- `VisitController` prüft per `@Valid` nur die Beschreibung (`@NotBlank`), das Datum gar nicht.
- `loadPetWithVisit()` hängt den neuen, ungespeicherten Besuch **vor** der Validierung an `pet.getVisits()`. Die Doppelbuchungsprüfung muss Besuche mit `isNew()` überspringen, sonst kollidiert jeder Besuch mit sich selbst.
- Es gibt kein `VisitRepository`; Besuche werden über `Owner` gespeichert. Die Tageszählung braucht eine eigene Abfrage.
- `Visit()` setzt das Datum auf `LocalDate.now()`. Tests müssen einen festen Tag verwenden, sonst schlagen sie sonntags fehl.
- `dataBinder.setValidator(...)` würde die Bean Validation ersetzen; der neue Validator wird zusätzlich aufgerufen.
- `I18nPropertiesSyncTest` vergleicht `messages_de.properties` mit `messages.properties`; `messages_en.properties` ist bewusst leer.

## Schritte

### Schritt 1 – `VisitRepository`

- Neues Interface `owner/VisitRepository` (Spring Data) mit `long countByDate(LocalDate date)`.

**Prüfung:** kompiliert. Die Zählung wird in Schritt 4 über das gemockte Repository abgedeckt, ein eigener Datenbanktest ist nicht vorgesehen.

### Schritt 2 – `VisitValidator`

- Neue Klasse `owner/VisitValidator` mit `VisitRepository` und `Clock`.
- `validate(Visit visit, Pet pet, Errors errors)` prüft in dieser Reihenfolge und stoppt beim ersten Fehler: erforderlich → Vergangenheit → Sonntag → Doppelbuchung (gespeicherte Besuche des Tiers, `!isNew()`) → Tageslimit (`countByDate >= 10`, außer bei Notfall).
- Fehlercodes: `required`, `visit.date.past`, `visit.date.sunday`, `visit.date.duplicate`, `visit.date.fullyBooked`.

**Prüfung:** Unit-Tests in Schritt 4.

### Schritt 3 – Einbindung

- `VisitController` bekommt `VisitRepository` und `Clock` und ruft den Validator in `processNewVisitForm` nach `@Valid` und vor `result.hasErrors()` auf.
- `@Bean Clock` (System-Zeitzone) in einer kleinen Konfigurationsklasse.
- Vier Meldungen in `messages.properties` (Englisch) und `messages_de.properties` (Deutsch).

**Prüfung:** Anwendung startet; Formular zeigt Fehler am Datumsfeld.

### Schritt 4 – Tests

- `VisitValidatorTests` mit festem `Clock` und gemocktem Repository: gestern abgelehnt, heute erlaubt, Sonntag abgelehnt, Doppelbuchung abgelehnt, ungespeicherter Besuch ignoriert, 9 erlaubt und 10 abgelehnt, Notfall bei 10 erlaubt, Notfall am Sonntag abgelehnt, fehlendes Datum abgelehnt.
- `VisitControllerTests`: festen Werktag als `Clock`, `processNewVisitFormSuccess` mit gültigem Datum, ein Fall mit Fehler am Feld `date`.
- Ausführen: `./mvnw test`

## Nicht im Scope

Feiertage, Obergrenze in der Zukunft, Änderungen am Formular, Konfigurierbarkeit des Limits, Release-Notes, Dokumentation.

## Risiken

- Zwei gleichzeitige Buchungen können das Limit knapp überschreiten (keine Sperre). Akzeptiert.
