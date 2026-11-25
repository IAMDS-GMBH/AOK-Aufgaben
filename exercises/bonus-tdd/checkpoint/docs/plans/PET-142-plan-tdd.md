# Plan: PET-142 – Ungültige Besuchstermine verhindern (TDD-Variante)

*Gleicher Inhalt wie der Referenzplan `PET-142-plan.md`, aber in anderer Reihenfolge: Die Tests kommen **vor** der Logik. Umfang dieser Bonusaufgabe: nur `VisitValidator` (ohne Einbindung in den Controller).*

## Bestätigte Regeln

1. Ein Datum ist erforderlich.
2. Besuche vor dem heutigen Serverdatum werden abgelehnt; heute ist erlaubt.
3. Sonntage werden abgelehnt.
4. Dasselbe Tier kann am selben Tag nicht zweimal gebucht werden.
5. Höchstens 10 Besuche pro Tag für die gesamte Praxis.
6. Notfälle (Beschreibung beginnt mit „NOTFALL", Groß-/Kleinschreibung egal, führende Leerzeichen ignoriert) sind **nur vom Tageslimit** ausgenommen. Alle anderen Regeln gelten auch für sie.

Geprüft wird nur beim Anlegen neuer Besuche.

## Befund im Code

- `loadPetWithVisit()` hängt den neuen, ungespeicherten Besuch **vor** der Validierung an `pet.getVisits()`. Die Doppelbuchungsprüfung muss Besuche mit `isNew()` überspringen, sonst kollidiert jeder Besuch mit sich selbst.
- Es gibt kein `VisitRepository`. Die Tageszählung braucht eine eigene Abfrage.
- `Visit()` setzt das Datum auf `LocalDate.now()`. Tests müssen einen festen Tag verwenden (`Clock`), sonst schlagen sie sonntags fehl.

## Schritte

### Schritt 1 – Gerüst

- Neues Interface `owner/VisitRepository` (Spring Data, `Repository<Visit, Integer>`) mit `long countByDate(LocalDate date)`.
- Neue Klasse `owner/VisitValidator` mit Konstruktor `(VisitRepository visits, Clock clock)` und Methode `validate(Visit visit, Pet pet, Errors errors)`. **Die Methode bleibt leer.**

**Prüfung:** kompiliert.

### Schritt 2 – Tests (rot)

- Neue Klasse `VisitValidatorTests` (Unit-Test, kein Spring-Kontext).
- Fester `Clock`: **Mittwoch, 11.03.2026**. `VisitRepository` per Mockito gemockt.
- Fehler werden am Feld `date` erwartet, mit diesen Codes: `required`, `visit.date.past`, `visit.date.sunday`, `visit.date.duplicate`, `visit.date.fullyBooked`.
- Testfälle (ein Test pro Zeile, Testname fachlich lesbar):

| # | Gegeben | Erwartet |
| --- | --- | --- |
| T1 | kein Datum | `required` |
| T2 | gestern (10.03.) | `visit.date.past` |
| T3 | heute (11.03.) | kein Fehler |
| T4 | Sonntag in der Zukunft (15.03.) | `visit.date.sunday` |
| T5 | Tier hat schon einen **gespeicherten** Besuch am selben Tag | `visit.date.duplicate` |
| T6 | Tier hat nur den **ungespeicherten** neuen Besuch an diesem Tag | kein Fehler |
| T7 | 9 Besuche an diesem Tag | kein Fehler |
| T8 | 10 Besuche an diesem Tag | `visit.date.fullyBooked` |
| T9 | Notfall, 10 Besuche an diesem Tag | kein Fehler |
| T10 | Notfall am Sonntag | `visit.date.sunday` |

- Ausführen: `./mvnw test -Dtest=VisitValidatorTests`

**Prüfung:** kompiliert; die Tests, die einen Fehler erwarten, sind **rot**.

### Schritt 3 – Logik (grün)

- `validate` prüft in dieser Reihenfolge und stoppt beim ersten Fehler: erforderlich → Vergangenheit → Sonntag → Doppelbuchung (gespeicherte Besuche des Tiers, `!isNew()`) → Tageslimit (`countByDate >= 10`, außer bei Notfall).
- **Keine Änderung an Dateien unter `src/test`.**

**Prüfung:** `./mvnw test` vollständig grün.

## Nicht im Scope

Einbindung in `VisitController`, `Clock`-Bean, Meldungstexte, Feiertage, Obergrenze in der Zukunft, Formular, Konfigurierbarkeit des Limits, Release-Notes, Dokumentation.
