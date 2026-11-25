# Phase 1 – Planen mit Plan Mode · Lösung

*Nachschlagewerk zu Phase 1 und Startpunkt für Phase 2.*

## Ergebnisse dieser Phase

| Ergebnis | Wo |
| --- | --- |
| Zwei Pläne zu PET-142: Lauf A (GPT-6 Luna) und Lauf B (Claude Opus 5.5) | in deinen Chat-Sessions |
| Ein geschärfter Plan aus Lauf B: alle vier Fachregeln, nichts Unverlangtes, prüfbare Schritte | in deiner Chat-Session (Lauf B) |
| Deine Beobachtungstabelle (Rückfragen, Regeln, Credits) | `aufgabe.md` |
| **Referenzplan**, mit dem alle in Phase 2 starten | [`checkpoint/docs/plans/PET-142-plan.md`](checkpoint/docs/plans/PET-142-plan.md) |

## Kernaussagen

1. **Planen schlägt Nicht-Planen.** Ohne Plan verschwinden Regeln still. Mit Plan werden Lücken sichtbar, bevor Code entsteht.
2. **Starkes Modell plant, günstiges Modell setzt um.** Das starke Modell fragt gründlicher und denkt den Code genauer durch. Die Umsetzung schafft dann ein günstiges Modell (Phase 2).
3. **Fachregeln bringst du ein.** Kein Modell findet eine Regel, die weder im Ticket noch im Code steht.

Im Mittelpunkt steht der **Ablauf Plan → Prüfen → Freigeben**. Zum Prüfen musst du den Code nicht kennen.

## Lösungen zu den Aufgaben

### Die Fachregeln und warum Regel 4 fehlt

| Nr. | Regel | Was die Modelle damit machen |
| --- | --- | --- |
| 1 | Vergangenheit verboten, heute erlaubt | Lücke im Ticket; wird meist gefragt |
| 2 | Doppelbuchung = dasselbe Tier am selben Tag | Lücke im Ticket; wird meist gefragt |
| 3 | max. 10 Besuche pro Tag, praxisweit | Lücke im Ticket; Anzahl wird gefragt, der Geltungsbereich („praxisweit") teils still angenommen |
| 4 | Notfall („NOTFALL" am Anfang der Beschreibung) ist **nur vom Tageslimit** ausgenommen | steht nirgends; **kein Modell fragt danach** |

Sonntag ist keine Fachregel, weil er schon im Ticket steht.

### Aufgabe 1.1 und 1.2 – Lauf A und Lauf B

| | Lauf A: Luna | Lauf B: Opus |
| --- | --- | --- |
| Rückfragen | 1–3, nur das Nötigste (Limit, Doppelbuchung, heute) | 3–6, gründlicher (zusätzlich z. B. Geltungsbereich, Konfigurierbarkeit, Pflichtdatum) |
| Regeln 1–3 | gefragt oder still angenommen | gefragt |
| Regel 4 Notfall | fehlt | fehlt |
| Plan | knapp, oft ohne Testfälle und Risiken, teils auf Englisch | ausführlich: Befund im Code, Testfälle, offene Punkte |
| Unverlangtes | wenig | möglich: konfigurierbares Limit, Release-Notes, Notiz in `copilot-instructions.md`, Formularänderung |
| Credits | ca. 1 | ca. 50–55 |

**Kernaussage des Vergleichs:** Beide sehen ähnliche Lücken. Luna fragt das Nötigste und nimmt den Rest still an. Opus fragt gründlicher und hält offene Punkte fest.

> ⚠️ **„Bestätigt" heißt nicht „gefragt".** Prüfe auch Punkte, die im Plan als bestätigt stehen, gegen deine eigenen Antworten. Im Test stand bei Luna der Geltungsbereich des Limits unter „Confirmed decisions", obwohl nie danach gefragt wurde.

**Reflexion:**

- *Haben beide Modelle dieselben Lücken erkannt?* Weitgehend ja: Limit, Doppelbuchung, „heute". Der Unterschied liegt darin, ob das Modell die Entscheidung an dich zurückgibt oder still annimmt.
- *Welche Regel kam in keinem Lauf zur Sprache?* Die Notfall-Regel. Sie steht weder im Ticket noch im Code, also kann kein Modell danach fragen.

### Aufgabe 1.3 – Plan prüfen und schärfen

| Prüffrage | Erwartetes Ergebnis |
| --- | --- |
| **Vollständig?** | Notfall-Regel ergänzen, inkl. „gilt nur für das Tageslimit, alle anderen Regeln gelten auch für Notfälle" |
| **Nur das Verlangte?** | streichen, falls vorhanden: konfigurierbares Limit, Release-Notes, Notiz in `copilot-instructions.md`, Formularänderung (z. B. `min`-Attribut), Branch- oder Commit-Vorschläge |
| **Prüfbar?** | Testfälle ergänzen, falls sie fehlen, z. B. „Notfall bei vollem Tag erlaubt", „Notfall am Sonntag abgelehnt" |

Beispiel für dein Feedback:

```text
Bitte ändere den Plan:
- Ergänze die Notfall-Regel: Ein Besuch, dessen Beschreibung mit „NOTFALL" beginnt,
  darf auch bei erreichtem Tageslimit gebucht werden. Alle anderen Regeln gelten auch für Notfälle.
- Ergänze Testfälle: Notfall bei vollem Tag erlaubt, Notfall am Sonntag abgelehnt.
- Streiche: konfigurierbares Limit (fest 10), Release-Notes, Notiz in copilot-instructions.md,
  Änderungen am Formular.
```

Feedback gibst du **vor** der Freigabe über die Review-Plan-Karte. Erst danach „Approve Plan Only".

**Reflexion:**

- *Was war deine Arbeit, was die von Copilot?* Copilot hat den Code analysiert und die Schritte entworfen. Du hast die Fachregeln eingebracht und den Umfang begrenzt.
- *Was hätte ein Agent ohne deine Ergänzung gebaut?* Eine Umsetzung ohne Notfall-Regel, dazu Extras, die niemand verlangt hat.

## Was es kostet (Testwerte, gleiches Ticket PET-142)

| Weg | Credits | Ergebnis |
| --- | --- | --- |
| Haiku, ohne Plan | 61 | 3 von 5 Regeln, Tests gelöscht |
| Luna, ohne Plan | 3 | 4 von 5 Regeln |
| Luna plant, Luna setzt um | 3 | 5 von 5, schwache Tests |
| **Opus plant + schärfen, Luna setzt um** | **ca. 80** (ca. 75 Plan + unter 10 Umsetzung) | **alle Regeln inkl. Notfall** |
| Opus plant, Opus setzt um | ca. 200 | 5 von 5, starke Tests, ohne Notfall |

*5 Regeln = Datum erforderlich, Vergangenheit/heute, Sonntag, Doppelbuchung, Tageslimit.*

## Typische Stolperstellen

| Stolperstelle | Besser so |
| --- | --- |
| Von sich aus Regeln erzählen | Nur beantworten, was gefragt wird. Sonst siehst du nicht, was das Modell allein findet. |
| Im Fragen-Karussell falsch klicken (z. B. „Pro Tier" statt „praxisweit") | Antworten genau mit den Fachregeln abgleichen |
| Erst „Approve Plan Only", dann nachschärfen | Die Session verlässt den Plan-Modus und darf Code ändern. Feedback immer vor der Freigabe. |
| „Implement Plan" / „Start Implementation" geklickt | Zurücksetzen. In Phase 1 wird nichts umgesetzt. |
| Plan auf technische Fehler prüfen | Nicht nötig. Prüfe nur: vollständig, nur Verlangtes, prüfbar. |

## Startpunkt für Phase 2

**Alle starten mit dem Referenzplan** [`checkpoint/docs/plans/PET-142-plan.md`](checkpoint/docs/plans/PET-142-plan.md), nicht mit dem eigenen Plan. Er entspricht einem geschärften Opus-Plan und enthält:

- alle Fachregeln, Notfall-Erkennung präzisiert (Groß-/Kleinschreibung egal, führende Leerzeichen ignoriert)
- vier Schritte mit Prüfkriterium: `VisitRepository` → `VisitValidator` → Einbindung → Tests
- „Nicht im Scope": Feiertage, Formular, konfigurierbares Limit, Release-Notes, Dokumentation

Der Referenzplan enthält auch Fallstricke im Code, die Opus gefunden hat. Ohne sie würde die Umsetzung in Phase 2 hängen:

- **`isNew()`-Selbstkollision:** Der neue Besuch hängt vor der Prüfung schon am Tier. Ohne `!isNew()` kollidiert jeder Besuch mit sich selbst.
- **Datum in Tests:** `Visit()` setzt heute als Datum. Ohne festen `Clock` schlagen Tests sonntags fehl.
- **`setValidator`** würde die Bean Validation ersetzen. Der neue Validator wird deshalb zusätzlich aufgerufen.
- **`I18nPropertiesSyncTest`** verlangt jede Meldung auch in `messages_de.properties`.

Für Phase 2 mitnehmen: deine Credits aus Lauf B inkl. Schärfen (für die Kostensumme in Aufgabe 2.5).
