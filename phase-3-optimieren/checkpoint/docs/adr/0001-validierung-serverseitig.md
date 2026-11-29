# ADR-0001: Fachliche Validierung erfolgt serverseitig

- **Status:** akzeptiert
- **Datum:** 2026-03-02

## Kontext

Fachliche Regeln wurden in der Vergangenheit teils im Formular (HTML-Attribute, JavaScript) und teils im Backend geprüft. Das führte zu abweichendem Verhalten und zu Regeln, die sich umgehen ließen.

## Entscheidung

- Fachliche Regeln werden **ausschließlich serverseitig** geprüft, in einer eigenen `Validator`-Klasse je Entität (Muster: `PetValidator`).
- Formulare und Templates erhalten **keine** zusätzliche fachliche Prüflogik (kein `min`/`max`, kein JavaScript).
- Fehler werden am betroffenen Feld gemeldet; Meldungen stehen in `messages.properties` und `messages_de.properties`.
- Ein zusätzlicher Validator wird **neben** der Bean Validation aufgerufen; `setValidator(...)` ist nicht zu verwenden, weil es die Bean Validation ersetzt.

## Konsequenzen

- Alle Regeln sind an einer Stelle testbar.
- Die Oberfläche zeigt Fehler erst nach dem Absenden. Das ist akzeptiert.
