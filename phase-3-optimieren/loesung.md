# Phase 3 – Optimieren mit Instructions & Skills · Lösung

*Nachschlagewerk zu Phase 3 und Startpunkt für den Einsatz im eigenen Projekt.*

## Ergebnisse dieser Phase

| Ergebnis | Wo |
| --- | --- |
| Zwei Reviews mit Urteil und bewerteten Befunden, dazwischen eine Korrekturrunde | `aufgabe.md`, Aufgaben 3.2 und 3.4 |
| `copilot-instructions.md` mit Verweisen auf ADRs und Skills | `.github/copilot-instructions.md` im PetClinicRepository |
| Zwei Architekturentscheidungen | `docs/adr/` im PetClinicRepository |
| Fachregeln des Fachbereichs, ergänzt um die Klärungen aus Phase 2 | `docs/fachregeln/besuche.md` |
| Skill, der die passenden Fachregel-Dokumente findet | `.github/skills/fachregeln/SKILL.md` |
| Wissenslandkarte | gemeinsam an der Folie (Kartenliste: `wissenskarten.md`) |
| Neuer Plan mit Luna + Harness und Vergleich mit Lauf A | Chat-Session, `aufgabe.md` Aufgabe 3.7 |

Referenzdateien: [`loesung-dateien/.github/`](loesung-dateien/.github/) (`copilot-instructions.md`, `instructions/java.instructions.md`, `skills/fachregeln/SKILL.md`), [`loesung-dateien/docs/fachregeln/`](loesung-dateien/docs/fachregeln/), MCP-Beispiel [`loesung-dateien/.vscode/mcp.json`](loesung-dateien/.vscode/mcp.json) · Review: [`checkpoint/.github/`](checkpoint/.github/), [`checkpoint/.review/`](checkpoint/.review/)

## Kernaussagen

1. **Wer umsetzt, prüft sich nicht selbst.** Ein Review-Agent mit frischem Kontext prüft gegen Ticket, Akzeptanzkriterien und echten Diff, führt die Tests selbst aus und belegt jedes Kriterium. Ohne prüfbare Akzeptanzkriterien kann auch er nur raten.
2. **Jedes Wissen hat eine Ebene und einen Zeitpunkt.** Immer gültig → Instruction; nur bei Bedarf → Skill; eigene Rolle → Agent; darf nie passieren → Hook.
3. **Ein guter Harness macht das günstige Modell klug.** Mit auffindbaren Fachregeln und ADRs kennt Luna die Notfall-Regel, die in Phase 1 kein Modell gefunden hat.

## Lösungen zu den Aufgaben – Teil A

### Aufgabe 3.1 – Review starten

Der Agent `review` hat ein festes Modell, darf lesen, suchen und **nur** `git status`, `git diff` und `./mvnw test` im Terminal ausführen. Er ändert nichts. Sein Vorgehen steht im Skill `anforderungs-review`: Änderungen erfassen → Tests selbst ausführen → jedes Akzeptanzkriterium einzeln belegen → Zusatzprüfungen → Urteil.

Dateien: [`checkpoint/.github/agents/review.agent.md`](checkpoint/.github/agents/review.agent.md), [`checkpoint/.github/skills/anforderungs-review/SKILL.md`](checkpoint/.github/skills/anforderungs-review/SKILL.md), [`checkpoint/.review/PET-142-akzeptanzkriterien.md`](checkpoint/.review/PET-142-akzeptanzkriterien.md)

**Warum frischer Kontext?** Der umsetzende Agent prüft gegen sein eigenes Verständnis und verteidigt seine Entscheidungen. Der Reviewer bekommt nur Anforderungen und den echten Diff, keine Zusammenfassung und keinen Chat. „Alle Tests grün" ist für ihn eine Behauptung, die er selbst nachprüft.

**Warum Akzeptanzkriterien?** Das Ticket allein nennt weder Notfall-Regel noch Fehlermeldungen. Ohne prüfbare Kriterien kann auch der beste Reviewer nur raten. Die Kriterien liegen in `.review/` (von Git ausgeschlossen), damit sie nicht im Diff auftauchen und in Teil B nicht den Skill ersetzen.

**Warum darf er Tests ausführen?** Ein Review, das nur Code liest, übernimmt die Testbehauptung des Umsetzers. Mit **Manual Permissions** siehst du jeden Befehl, bevor er läuft.

### Aufgabe 3.2 – Befunde bewerten

**Im Realtest 19.11.** (Luna, Referenzplan; deine Befunde können anders ausfallen, die Reviews streuen auch bei gleichem Stand):

| Review | Urteil | Befund | Kriterium |
| --- | --- | --- | --- |
| 1 | nacharbeiten | Kein Test „anderes Tier hat am selben Tag einen Besuch → erlaubt" | AK-4, RB-3 |
| 2 (nach Korrektur) | nacharbeiten | Meldungstexte weichen von der Tabelle in AK-8 ab (**blockierend**). Review 1 hatte AK-8 als „erfüllt" gewertet, ohne `messages*.properties` zu öffnen. | AK-8 |
| 3 (nach 2. Korrektur) | freigeben | keine | – |

Je Review ca. 1–2 Credits und 1–2,5 min, `./mvnw test` ca. 7 s.

**Beispiel für „Beleg selbst prüfen":** Der in der Korrektur ergänzte Test `acceptsVisitWhenAnotherPetHasVisitOnSameDay` legt gar kein zweites Tier an. Er setzt nur `countByDate` auf 1 und prüft ein Tier ohne Besuche. Beide folgenden Reviews haben ihn als Beleg für AK-4 akzeptiert. Er schließt nur einen Fehler aus (Doppelbuchung über die Tageszählung statt über das Tier), belegt aber nicht den Fall aus dem Beispiel. Ein echter Beleg wäre: zweites Tier mit gespeichertem Besuch am selben Tag anlegen, dann für das erste Tier buchen. Ob und wie das bei euch auftritt, hängt von der jeweiligen Umsetzung ab.

**Weitere mögliche Befunde** (aus früheren Testläufen, je nach Umsetzung):

| Befund | Schwere | Kriterium |
| --- | --- | --- |
| Controller-Tests mocken den Validator, die Regeln laufen dort in keinem Test | wichtig | RB-3 |
| Repository im Validator-Test gemockt, `countByDate` wird nie gegen die Datenbank geprüft | wichtig / Hinweis | AK-5, RB-3 |
| Kein Test für „9 vorhanden → erlaubt" (nur „10 → abgelehnt") | wichtig | AK-5 |
| Notfall-Erkennung ohne Test für führende Leerzeichen bzw. „Kein Notfall" | wichtig | AK-6 |
| Englische Meldungen fehlen oder stehen in der falschen Datei | wichtig | AK-8 |
| Leere oder ungenutzte Dateien nach einem Zurücksetzen (z. B. leere `VisitValidator`-Klasse, ungenutztes `countByDate`) | Hinweis bis blockierend | RB-4 |

**Fehlalarme erkennen:** Abweichung vom Plan, obwohl alle Kriterien erfüllt sind (z. B. andere Klassennamen) → Hinweis, kein Fehler. Befund ohne Datei/Zeile → nachfragen oder verwerfen.

**Mindestens einen Beleg selbst prüfen:** Auch der Review-Agent kann irren (siehe Retro-Test vom 12.11.: „Beide meldeten 27 bestandene Tests" stimmte nicht).

### Aufgabe 3.3 – Korrekturrunde

- In der **Umsetzungs-Session** korrigieren: Dort gelten Plan und Regel-Block weiter, der Agent kennt den Code.
- Nur ausgewählte Befunde weitergeben, nicht den ganzen Review-Text. Sonst „repariert" der Agent auch Hinweise und Stilfragen.
- „Passe keine Tests an, nur damit sie grün werden" ist die wichtigste Zeile: Ein Agent, der einen Befund schließen soll, nimmt sonst gern den kürzesten Weg.
- Höchstens eine Runde. Was danach offen ist, entscheidet der Mensch (Best Practice: maximal 1–2 Runden, dann übernimmt ein Mensch).

### Aufgabe 3.4 – Erneut prüfen

- Wieder **neue** Session: Der Reviewer soll nicht wissen, was er beim ersten Mal gefunden hat. Sonst bestätigt er nur, dass „die genannten Punkte erledigt" sind, und übersieht neue Fehler aus der Korrektur.
- Erwartbar: weniger blockierende Befunde, Urteil eher „freigeben" oder „nacharbeiten" mit Hinweisen. Neue Befunde durch die Korrektur sind möglich und ein gutes Gesprächsthema.
- Auch möglich: Review 2 findet etwas, das **schon vorher** falsch war und Review 1 übersehen hat (im Realtest: AK-8). Ein Review ist kein Beweis. Ob danach eine weitere Korrekturrunde folgt, entscheidest du.

**Reflexion:** Die meisten Befunde sind **ticketspezifisch** und gehören in die Akzeptanzkriterien, nicht in eine Instruction. Dauerhaft ablegen lohnt sich nur, was über das Ticket hinaus gilt: Fachregeln für Besuche (→ `docs/fachregeln/besuche.md`, gefunden über den Skill `fachregeln`, Teil B) und technische Entscheidungen (→ ADR).

## Lösungen zu den Aufgaben – Teil B

### Aufgabe 3.5 – Wissenslandkarte

| Karte | Ebene | Mechanismus | Wann |
| --- | --- | --- | --- |
| 1 Testbefehl `./mvnw test` | Repository | Instruction | immer |
| 2 Validierung nur serverseitig | Repository | ADR in `docs/adr/` + Verweis in der Instruction | Planen |
| 3 Notfälle ohne Tageslimit | Repository (gepflegt vom Fachbereich) | Fachregel-Dokument, gefunden über Skill `fachregeln`; später ggf. Confluence per MCP | Planen, Umsetzen, Prüfen (bei Bedarf) |
| 4 Keine Versichertendaten | Unternehmen | Instruction auf Unternehmensebene; harte Grenze: Hook | immer |
| 5 Release-Notes Kunde X | Repository | Skill (Release-Notes-Pflege) oder Instruction | Abschluss |
| 6 QS-Review-Checkliste | Unternehmen / Repository | Skill, ausgeführt durch einen Review-Agenten | Prüfen |
| 7 Tests nie löschen | Unternehmen | Instruction; harte Grenze: Hook | immer |
| 8 „Antworte kurz, auf Deutsch" | Nutzer | persönliche Instruction (`~/.copilot/copilot-instructions.md`) | immer |
| 9 `prod-export` sperren | Unternehmen | Hook (PreToolUse): blockiert jeden Lese- und Suchzugriff auf `testdaten/prod-export/`, bevor das Tool läuft. Eine Instruction allein reicht nicht: Das Modell kann sie übersehen, und schon ein einziger Zugriff bringt Versichertendaten in den Prompt | immer (vor jedem Tool-Aufruf) |
| 10 Agent committet nie | Repository (Teamregel) | Hook (PreToolUse) in `.github/hooks/`: lehnt Terminal-Befehle mit `git commit`/`git push` ab. Vergleich Phase 2: Dort stand die Regel nur im Prompt, und ihr musstet nach jedem Schritt prüfen, ob committet wurde | vor jedem Terminal-Befehl |
| 11 API-Richtlinie | Unternehmen (gilt für alle Teams, nicht nur dieses Repo) | zentrales Dokument, aus der Instruction verlinkt oder per MCP (z. B. Confluence) erreichbar; nicht kopieren, sonst veraltet es | Planen |
| 12 Mein Laptop-Setup | Nutzer | persönlicher Skill (`~/.copilot/skills/`): betrifft nur meinen Rechner, wird nur bei Bedarf geladen | bei Bedarf |
| 13 Ton, wenn Agent fertig | Nutzer | persönlicher Hook (`~/.copilot/hooks/`, Ereignis Sitzungsende): blockiert nichts, sondern löst etwas aus | Sitzungsende |

**Hooks können zweierlei:** sperren (9, 10: Werkzeugaufruf wird abgelehnt) und automatisieren (13: etwas passiert garantiert, z. B. Benachrichtigung oder Formatierung nach jeder Änderung). In beiden Fällen entscheidet nicht das Modell, sondern ein Skript.

**Nutzerebene:** Was nur mich betrifft (8, 12, 13), gehört nicht ins Repository. Es liegt unter `~/.copilot/` und gilt in allen meinen Projekten.

**Leitfrage für Zweifelsfälle:** „Muss das Modell es immer wissen, oder nur, wenn es um dieses Thema geht?" Immer → Instruction (kostet bei jedem Aufruf Kontext). Bei Bedarf → Skill (wird nur geladen, wenn die `description` passt).

### Aufgabe 3.6 – Fachregeln auffindbar machen

Referenz: [`loesung-dateien/docs/fachregeln/besuche.md`](loesung-dateien/docs/fachregeln/besuche.md), [`loesung-dateien/.github/skills/fachregeln/SKILL.md`](loesung-dateien/.github/skills/fachregeln/SKILL.md)

- **Trennung von Inhalt und Suche:** Die Regeln stehen im Dokument des Fachbereichs, der Skill beschreibt nur das Vorgehen (Übersicht lesen → passende Dokumente wählen → Regeln mit Nummer übernehmen → bei Lücken nachfragen). Neue Themen brauchen ein neues Dokument und eine Zeile in der Übersicht, aber keinen neuen Skill.
- **Klärungen:** Fachliche Antworten aus Phase 2 gehören ins Dokument (A, C, D, F, G, H), mit Bezug zur Regel und zum Ticket. Die Architektur-Antwort B (Zählen per Datenbankabfrage) ist keine Fachregel, sondern ein Kandidat für ein ADR. E (Formular bleibt) ist durch ADR-0001 abgedeckt.
- **Abgrenzung:** Akzeptanzkriterien gelten für **ein Ticket** und dienen der Prüfung. Die Fachregeln gelten für **alle** Besuche und werden beim Planen, Umsetzen und Prüfen gelesen.
- **`description`** mit den Begriffen, unter denen jemand sucht: Fachregel, Fachbereich, Geschäftsregel, Besuch, Termin, Buchung, Visit, Tageslimit, Notfall
- **Nur lesen:** Der Skill verbietet, Fachregel-Dokumente ohne Anweisung zu ändern. Sonst „korrigiert" ein Agent die Regel, statt den Code.
- **Ausblick MCP:** Liegt das Reglement in Confluence (oder stehen Fachentscheidungen in Jira), bekommt der Skill einen zusätzlichen Abschnitt mit Suchort und Labels, der Zugriff läuft über einen MCP-Server in `.vscode/mcp.json`. Atlassian Cloud: offizieller Rovo MCP Server (OAuth). Server/Data Center: z. B. `mcp-atlassian` per Docker mit Personal Access Token, nur lesend. Vorher klären: Freigabe durch IT-Sicherheit und Datenschutz, welche Bereiche der Agent lesen darf, und dass Seiten gepflegt und gelabelt sind. Ein MCP-Server ersetzt keine Pflege, er macht nur auffindbar, was gepflegt ist.

### Aufgabe 3.7 – Noch einmal planen

**Warum vorher den Phase-2-Stand beiseitelegen?** Sonst liest Luna die fertige Umsetzung (`VisitValidator`, Tests, Meldungen) und den Referenzplan in `docs/plans/` und plant „gegen" vorhandenen Code. Dann ist nicht mehr erkennbar, ob die Notfall-Regel aus den Fachregeln kommt. `git stash push -u … src docs/plans` legt nur Code und Plan beiseite, auch neue Dateien (`-u`). ADRs, Fachregeln, Skill und Instructions bleiben, `.review/` ist ohnehin ignoriert. `git stash pop` holt den Stand zurück.

| Kriterium | Phase 1, Lauf A (Luna) | Phase 3 (Luna + Harness) |
| --- | --- | --- |
| Notfall-Regel enthalten? | nein | ja (Skill `fachregeln` → `besuche.md`) |
| Fachregeln aus Phase 1 abgedeckt (von 4) | 3, teils still angenommen | 4, mit Nummern FR-1 … FR-5 |
| Formular- oder JavaScript-Prüfungen vorgeschlagen? | möglich | nein (ADR-0001) |
| `Clock` / `isNew()` berücksichtigt? | nein | `Clock` ja (ADR-0002); `isNew()` teils: steht in keinem Dokument. Im Realtest 19.11. stand im Plan „der gerade eingereichte, ungespeicherte Besuch zählt nicht als bestehende Buchung", in anderen Läufen fehlt es (Diskussion: ADR oder Java-Instruction?) |
| Skill `fachregeln` geladen und `besuche.md` gelesen? (Referenzen) | – (gab es noch nicht) | ja: Skill `fachregeln` → `docs/fachregeln/README.md` → `besuche.md` |
| Weitere geladene Instructions und ADRs (Referenzen) | keine aus dem Repository | `copilot-instructions.md`, ADR-0001, ADR-0002 |
| Credits | ca. 1–2 | ca. 1–2 (Realtest 19.11.: 1,4) |

Dazu weniger oder keine fachlichen Rückfragen, weil die Fachregeln schon dokumentiert sind. Im Realtest blieb nur eine **technische** Rückfrage: Tageszählung über das vorhandene `OwnerRepository` oder ein neues `VisitRepository`? Das ist Klärung B, also ein Kandidat für ein ADR, keine Fachregel.

> ⚠️ **Klärungen machen den Unterschied.** Fehlt in `besuche.md` die Klärung C (Groß-/Kleinschreibung egal, führende Leerzeichen ignoriert), bleibt die Notfall-Erkennung offen. Im Realtest hat Luna einmal nachgefragt und dabei „exakt ‚NOTFALL'" empfohlen, einmal gar nicht gefragt und nur „beginnt mit NOTFALL" geplant. In beiden Fällen scheitert die Umsetzung später an AK-6. Mit eingetragener Klärung C steht die Regel vollständig im Plan.

> 💡 **Sprache des Harness:** Lässt du Skill und `copilot-instructions.md` von Copilot schreiben, sind sie oft englisch. Dann wird auch der Plan englisch. Wer deutsche Pläne will, schreibt den Harness auf Deutsch oder legt die Sprache in der Instruction fest.

**Reflexion:** Das günstige Modell kannte jetzt die Notfall-Regel, die in Phase 1 nicht einmal das starke Modell kannte. Nicht das Modell ist klüger geworden, sondern sein Kontext. Und der Kontext kommt aus einer Quelle, die der Fachbereich pflegt.

## Typische Stolperstellen

| Stolperstelle | Was tun |
| --- | --- |
| Agent `review` erscheint nicht im Picker | Datei unter `.github/agents/` prüfen; notfalls Inhalt der Agent-Datei als Prompt in einer neuen Session verwenden |
| Agent liest den Skill nicht | Referenzen ansehen; `SKILL.md` per `#file:` anhängen |
| Akzeptanzkriterien nicht gefunden | `.review/` muss im PetClinicRepository liegen (nicht im Übungspaket); per `#file:` anhängen |
| `./mvnw test` dauert lange oder scheitert am Build | Ergebnis abwarten bzw. Befund „nicht prüfbar" akzeptieren; Windows: `.\mvnw.cmd test` |
| Agent will andere Befehle ausführen oder Dateien ändern | Ablehnen (Manual Permissions). Gutes Beispiel, warum Tools im Agenten begrenzt werden |
| Agent sieht neue Dateien nicht | `#search/changes` im Prompt vergessen; `git status` zeigt auch ungetrackte Dateien |
| Korrektur „repariert" Tests statt Code | Änderung verwerfen, Befund noch einmal mit „keine Tests anpassen" weitergeben |
| Review findet nichts | Spalte „Beleg (Test)" prüfen: Sind die Belege echte Verhaltens-Tests? Mindestens einen Beleg selbst öffnen |
| Skill wird nicht geladen (Teil B) | Referenzen der Antwort ansehen, `description` schärfen; notfalls im Prompt: „Beachte die Fachregeln." |
| In 3.7 „Implement with Autopilot" geklickt | Luna setzt ohne Prüfung alles um. Code mit `git stash push -u -m "3.7-Versehen" src` beiseitelegen (oder verwerfen), dann `git stash list` prüfen: `git stash pop` holt immer den **obersten** Eintrag, der Phase-2-Stand liegt dann darunter (`git stash pop stash@{1}`) |
| Plan in 3.7 beschreibt vorhandenen Code („`VisitValidator` existiert bereits") | Phase-2-Stand nicht beiseitegelegt: `git stash push -u -m "Phase-2-Stand" src docs/plans`, neue Session |
| `git stash pop` meldet Konflikt | Luna hat in 3.7 eine Datei unter `docs/plans/` oder `src/` angelegt: diese löschen, dann erneut `git stash pop` |
| Skill geladen, aber `besuche.md` nicht gelesen | Referenzen ansehen; Pfad im Skill und Zeile in der Übersicht `README.md` prüfen (Stichworte passend?) |
| Copilot schreibt die Regeln in den Skill | Zurück zur Trennung: Regeln ins Dokument, Skill beschreibt nur die Suche |

## Startpunkt für das eigene Projekt

- **Ablauf:** Planen mit starkem Modell → Plan prüfen (vollständig, nur Verlangtes, prüfbar) → Umsetzen mit günstigem Modell, Schritt für Schritt → Review mit frischem Kontext gegen Akzeptanzkriterien → eine Korrekturrunde → Wissen, das über das Ticket hinaus gilt, als Skill oder ADR ablegen.
- **Review-Agent übernehmen:** `review.agent.md` und `anforderungs-review` sind projektneutral. Wichtig ist, dass eure Tickets prüfbare Akzeptanzkriterien haben.
- **Erste Schritte im eigenen Repository:** eine `copilot-instructions.md` mit euren Arbeitsregeln, Fachregeln dort, wo der Fachbereich sie pflegt (`docs/fachregeln/` oder Confluence), plus ein Skill `fachregeln`, der sie findet, ADRs für technische Entscheidungen.
- **Fachregeln in Confluence/Jira:** MCP-Server in `.vscode/mcp.json` (Beispiel in `loesung-dateien/`), nur lesend, nach Freigabe durch IT-Sicherheit und Datenschutz. Der Skill nennt Bereich und Labels.
- **Ebene klären:** Was im ganzen Unternehmen gilt, gehört nicht in jedes Repository, sondern zentral nach `as-awesome-copilot`. Klärt, wer Instructions und Skills pflegt.
