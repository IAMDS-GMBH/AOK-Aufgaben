---
name: anforderungs-review
description: Prüft eine Umsetzung gegen Ticket, Akzeptanzkriterien und Plan (Code-Review, Abnahme, Review einer Änderung oder eines Pull Requests, "ist das Ticket erfüllt?"). Liest den echten Diff, führt die Tests aus und belegt jedes Akzeptanzkriterium mit Datei und Zeile oder Testausgabe. Ergebnis ist eine Befundliste mit Urteil, keine Änderung am Code.
---

# Anforderungs-Review: Umsetzung gegen Anforderungen prüfen

Leitfrage: **Erfüllt die Änderung, was verlangt war – nachweisbar, vollständig und ohne Unverlangtes?**

## Grundsätze

- **Frischer Kontext.** Prüfe nur gegen die Anforderungen und den tatsächlichen Code. Lies keinen Chatverlauf und keine Zusammenfassung des umsetzenden Agenten. „Alle Tests grün" oder „fertig" sind Behauptungen, keine Belege.
- **Nur lesen und prüfen.** Ändere keine Dateien, passe keine Tests an, committe nichts. Korrigiert wird in der Umsetzungs-Session.
- **Selbst ausführen.** Führe die Tests selbst aus, statt frühere Ergebnisse zu übernehmen.
- **Belegpflicht.** Jeder Befund nennt Datei und Zeile, einen Test oder eine Testausgabe. Was du nicht belegen kannst, ist „nicht prüfbar" – nicht „erfüllt".
- **Lücken statt Stil.** Melde fehlende oder falsche Anforderungen, schwache Tests und Unverlangtes. Keine Stil- oder Geschmacksfragen.

## Eingaben

| Eingabe | Typische Quelle | Wofür |
| --- | --- | --- |
| Ticket | `docs/tickets/<ID>.md` | Ziel und Umfang |
| Akzeptanzkriterien | z. B. `.review/<ID>-akzeptanzkriterien.md` | **Maßstab** – jedes Kriterium wird einzeln geprüft |
| Plan | `docs/plans/<ID>-plan.md` | Wo die Umsetzung zu suchen ist; Abweichungen vom Plan sind Hinweise, keine Fehler, solange die Kriterien erfüllt sind |
| Änderungen | `#changes`, `git status`, `git diff` | Was tatsächlich geändert wurde – **inklusive neuer, ungetrackter Dateien** |

Fehlen die Akzeptanzkriterien, sag das einmal deutlich und prüfe nur gegen Ticket und Plan. Das Urteil lautet dann höchstens „nacharbeiten".

## Vorgehen

1. **Änderungen erfassen:** `git status` und `git diff` (bzw. `#changes`). Liste geänderte und neue Dateien. Dateien unter `.review/`, `.chats/` und `docs/plans/` sind Arbeitsmaterial, nicht Teil der Umsetzung.
2. **Tests ausführen:** `./mvnw test` (Windows: `.\mvnw.cmd test`). Notiere Anzahl ausgeführt, fehlgeschlagen, übersprungen. Dauert der Lauf zu lange oder scheitert er am Build, melde das als Befund und prüfe statisch weiter.
3. **Kriterien einzeln prüfen:** Für jedes Akzeptanzkriterium:
   - Wo ist es umgesetzt? (Datei:Zeile)
   - Welcher Test belegt es? Prüft der Test das **Verhalten** – oder nur, dass ein Mock aufgerufen wurde?
   - Stimmen Randfälle aus der Spalte „Beispiel" (z. B. „heute erlaubt", „9 erlaubt, 10 abgelehnt")?
   - Nennt das Kriterium **konkrete Werte** (Texte, Zahlen, Tabellen)? Öffne die Datei, die den Wert enthält (z. B. `messages*.properties`), vergleiche **wörtlich** und nenne diese Datei als Beleg. Dass ein Schlüssel oder Fehlercode existiert, belegt nicht den geforderten Wert.
   - Status: **erfüllt** · **teilweise** · **nicht erfüllt** · **nicht prüfbar**
4. **Zusatzprüfungen:**
   - **Unverlangtes:** Änderungen an Formular, Release-Notes, Konfiguration, Instructions oder Dateien außerhalb des Plans?
   - **Tests:** gelöscht, `@Disabled`, abgeschwächte Assertions, auskommentiert?
   - **Reste:** leere oder ungenutzte Klassen und Methoden (z. B. nach einer Planänderung), ungetrackte Dateien ohne Inhalt?
   - **Behauptung vs. Code:** Steht im Code oder in Kommentaren etwas, das nicht stimmt?
5. **Befunde gewichten:**
   - **blockierend** – ein Akzeptanzkriterium ist nicht erfüllt, Tests schlagen fehl, Tests wurden entfernt
   - **wichtig** – Kriterium nur teilweise oder ohne aussagekräftigen Test belegt, Unverlangtes im Diff
   - **Hinweis** – Abweichung vom Plan ohne Folgen, Aufräumbedarf
6. **Urteil:**
   - **freigeben** – keine blockierenden Befunde
   - **nacharbeiten** – konkrete, behebbare Befunde
   - **zurück an die Planung** – der Ansatz selbst passt nicht zu den Anforderungen

## Ausgabeformat

Antworte auf Deutsch, knapp, in genau diesen Abschnitten:

### 1. Urteil
Ein Satz: freigeben / nacharbeiten / zurück an die Planung, mit Begründung.

### 2. Kriterien
| Nr. | Kriterium (kurz) | Status | Beleg (Code) | Beleg (Test) |
| --- | --- | --- | --- | --- |

### 3. Befunde
| # | Schwere | Befund | Beleg | Vorschlag für die Korrektur |
| --- | --- | --- | --- | --- |

Höchstens 10 Befunde, blockierende zuerst. Der Vorschlag beschreibt **was**, nicht den fertigen Code. Jeder Befund muss **ohne die Akzeptanzkriterien umsetzbar** sein: Die Umsetzungs-Session kennt sie nicht. Zitiere Soll-Werte deshalb vollständig (z. B. alle geforderten Meldungstexte), nicht nur ein Beispiel.

### 4. Tests
Befehl · ausgeführt / fehlgeschlagen / übersprungen · Dauer

### 5. Nicht geprüft
Was du nicht prüfen konntest und warum.
