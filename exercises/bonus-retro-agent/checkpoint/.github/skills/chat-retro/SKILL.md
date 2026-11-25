---
name: chat-retro
description: Wertet exportierte VS-Code-Copilot-Chats (JSON aus "Chat: Export Chat") aus. Findet, was der Mensch beigesteuert hat (Arbeitsregeln, Antworten auf Rückfragen, Korrekturen), was der Agent still entschieden oder ungefragt getan hat und ob seine Abschlussmeldung zu den Änderungen passt. Nutzen für eine Retro oder um aus einem Chat Instructions, Skills und ADRs abzuleiten.
---

# Chat-Retro: exportierte Copilot-Chats auswerten

Leitfrage: **Was aus diesem Chat gilt über diese Session hinaus, und wohin gehört es?**

Ein Chat ohne Fehler ist kein leerer Befund. Auch ein gut gelaufener Chat enthält Wissen, das der Mensch eingebracht hat und das in der nächsten Session fehlt.

## Aufbau eines Exports

Ein Export ist ein JSON-Objekt mit einer Liste `requests`. Jeder Eintrag ist **ein Prompt mit der Antwort des Agenten**.

| Feld | Bedeutung |
| --- | --- |
| `message.text` | der Prompt des Menschen |
| `modelId` | verwendetes Modell |
| `copilotCredits` | Credits dieser Anfrage |
| `elapsedMs` | Rechenzeit in Millisekunden (ohne Wartezeit auf den Menschen) |
| `result.timings.totalElapsed` | Gesamtdauer inkl. Wartezeit |
| `response` | Liste der Antwortteile, Art steht in `kind` |

| `response[].kind` | Inhalt |
| --- | --- |
| *(leer)* mit `value` | Antworttext des Agenten |
| `toolInvocationSerialized` | Tool-Aufruf: `toolId`, Beschreibung in `invocationMessage.value` bzw. `pastTenseMessage.value` |
| `questionCarousel` | Rückfrage: Einleitung in `message.value`, Fragen in `questions[].title` und `questions[].options[].label`, Antworten in `data` |
| `planReview` | vorgelegter Plan in `content`, Entscheidung in `data.action` |
| `externalEdit` | geänderte Datei in `uri.fsPath` |
| `thinking` | interne Überlegungen, ignorieren |

Exporte sind groß (150–600 KB). **Nicht vollständig lesen**, sondern gezielt suchen. Liegt eine Zusammenfassung `.chats/*.md` vor (siehe unten), diese bevorzugen.

## Vorgehen

### 1. Beiträge des Menschen (Hauptergebnis)

- **Arbeitsregeln:** Regel-Block oder Aufzählungen im ersten Prompt („Regeln:", „Committe nichts", „nur diesen Schritt" …).
- **Antworten auf Rückfragen:** jedes `questionCarousel` mit Frage, gewählter Antwort und den Folgen im weiteren Verlauf.
- **Korrekturen:** Prompts mit „nein", „stopp", „zurück", „nicht so", „falsch", „lass das", „rückgängig".
- **Fachliche Informationen im Prompt:** Regeln, die der Mensch nachgereicht hat (z. B. „Es gibt noch die Regel …").

### 2. Stille Entscheidungen und ungefragte Aktionen des Agenten

- Annahmen im Antworttext oder Plan: „Annahme", „Vorschlag", „assume", „Confirmed decisions", „vorerst". Prüfen: Wurde das wirklich gefragt?
- Tool-Aufrufe mit `commit`, `release-notes`, `copilot-instructions`, `rm `, `Delete`, `Remove`, `@Disabled`.
- Geänderte Dateien, die nicht im Plan stehen.

### 3. Behauptung vs. Realität

Vergleiche die Abschlussmeldungen des Agenten mit den **Änderungen** (vom Menschen mitgegeben, z. B. über `#changes`):

- Stimmen die genannten Dateien und Tests mit den Änderungen überein? **Neue, ungetrackte Dateien** gehören dazu.
- Wurde die volle Testsuite ausgeführt oder nur einzelne Tests (Befehle in den Tool-Aufrufen)?
- Gibt es Code, der nach einer Planänderung ungenutzt geblieben ist, oder Tests, die nur Mocks prüfen?
- Fehlen die Änderungen, sag das und beschränke dich auf den Chat.

### 4. Kennzahlen

Anzahl Prompts, Rückfragen, Korrekturen, Summe `copilotCredits`, Summe `elapsedMs`.

## Einordnen

| Art des Beitrags | Beispiel | Ziel |
| --- | --- | --- |
| Arbeitsregel, gilt in jeder Session | „Committe nichts", „ein Schritt pro Prompt", „Tests nie löschen" | Instruction (`.github/copilot-instructions.md`) |
| Fachliche Entscheidung | „Notfälle zählen beim Tageslimit mit", „leeres Datum ablehnen" | Fachregel-Dokument (z. B. `docs/fachregeln/besuche.md`) |
| Technische Entscheidung mit Begründung | „Tageszählung per Datenbankabfrage", „Zeit über `Clock`" | ADR in `docs/adr/` |
| Persönliche Vorliebe | „antworte kurz", „auf Deutsch" | persönliche Instruction (Nutzerebene) |
| Gilt nur für diese Aufgabe | „setze jetzt Schritt 3 um" | keine Regel |
| Darf niemals passieren | „nie auf `main` committen" | Instruction, als harte Grenze Hook (nur nennen) |

**Ebene:** nur diese Person → Nutzer · dieses Projekt/Team → Repository · alle Teams → Unternehmen (Org-Instructions bzw. zentrales Repository).

Arbeitsregeln, die für alle im Team gelten sollen, gehören mindestens ins **Repository**, oft ins **Unternehmen**. Die Nutzerebene ist für persönliche Vorlieben gedacht, nicht für Teamregeln.

## Belegpflicht

- Jeder Befund nennt seine Quelle: **Prompt-Nr. + kurzes Zitat** oder **Tool-Aufruf**.
- Keine Zahl und keine Behauptung ohne Beleg. Was sich nicht belegen lässt, als „nicht belegt" kennzeichnen.
- Aussagen über mehrere Modelle oder Läufe nur, wenn jede einzeln belegt ist.

## Zusammenfassung per Skript

Ist Python verfügbar, erzeugt das Skript eine kompakte Übersicht, die statt des Exports ausgewertet werden kann:

```bash
python3 .github/skills/chat-retro/scripts/summarize_chat.py .chats/phase-2.json > .chats/phase-2.md
```
