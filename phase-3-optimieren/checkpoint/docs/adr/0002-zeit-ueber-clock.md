# ADR-0002: Zeitabhängige Logik nutzt `java.time.Clock`

- **Status:** akzeptiert
- **Datum:** 2026-05-18

## Kontext

Tests, die `LocalDate.now()` verwenden, hängen vom Ausführungstag ab und schlagen z. B. an Sonntagen oder zum Monatswechsel fehl.

## Entscheidung

- Code, der „heute" braucht, erhält eine `java.time.Clock` per Konstruktor und verwendet `LocalDate.now(clock)`.
- Die Anwendung stellt eine `Clock`-Bean mit der System-Zeitzone bereit.
- Tests verwenden eine feste `Clock` (`Clock.fixed(...)`) auf einem Werktag.

## Konsequenzen

- Tests sind unabhängig vom Ausführungstag.
- Konstruktoren betroffener Klassen erhalten einen zusätzlichen Parameter.
