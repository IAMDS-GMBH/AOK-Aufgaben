# Bonus – Retro-Agent · Lösung

*Nachschlagewerk zur Bonusaufgabe. Übernommen aus Phase 3, Teil A (Stand 13.11.2026).*

## Kernaussage

**Was du in einer Session beisteuerst, fehlt in der nächsten.** Der Retro-Agent findet es im eigenen Chat: Arbeitsregeln → Instruction, fachliche Entscheidungen → Skill, technische Entscheidungen → ADR.

Abgrenzung zum Review-Agenten (Phase 3): Der Review-Agent prüft das **Ergebnis** gegen die Anforderungen. Der Retro-Agent wertet den **Weg** aus (Chat + Änderungen) und sucht das Wissen, das der Mensch eingebracht hat.

## Aufgabe B.2 – Retro-Agent

Der Agent `retro` hat ein festes, günstiges Modell und nur Lese-Tools. Er soll auswerten, nicht ändern. Er sucht nicht nach Fehlern, sondern nach dem, was **du beigesteuert** hast. Deshalb liefert auch ein gut gelaufener Chat Ergebnisse.

Dateien: [`checkpoint/.github/agents/retro.agent.md`](checkpoint/.github/agents/retro.agent.md), [`checkpoint/.github/skills/chat-retro/SKILL.md`](checkpoint/.github/skills/chat-retro/SKILL.md)

## Aufgabe B.3 – Vorschläge bewerten

**Mit Referenzplan** (Regel-Block + wenige Entscheidungen):

| Vorschlag | Art | Ziel | Ebene |
| --- | --- | --- | --- |
| „Setze nur den genannten Planschritt um und stoppe." | Arbeitsregel | Instruction | Repository |
| „Committe nie selbst." | Arbeitsregel | Instruction | Repository, eher Unternehmen |
| „Lösche oder deaktiviere niemals Tests; bei Fehlschlag stoppen und fragen." | Arbeitsregel | Instruction; harte Grenze: Hook | Unternehmen |
| „Bei offenen Entscheidungen nachfragen, statt anzunehmen." | Arbeitsregel | Instruction | Unternehmen |
| „Schlägt ein Test wegen fehlender Testdaten fehl, Fixture ergänzen statt Test ändern." | Arbeitsregel | Instruction oder verwerfen (einmalig) | Repository |

**Mit eigenem Opus-Plan** kommen fachliche und technische Entscheidungen aus Rückfragen hinzu, z. B.:

| Vorschlag | Art | Ziel |
| --- | --- | --- |
| „Notfälle zählen beim Tageslimit mit" | fachlich | Fachregeln (`docs/fachregeln/besuche.md`, gefunden über Skill `fachregeln`) |
| „NOTFALL ohne Beachtung von Groß-/Kleinschreibung, führende Leerzeichen ignorieren" | fachlich | Fachregeln |
| „Leeres Datum ablehnen", „Limit fest 10" | fachlich | Fachregeln |
| „Tageszählung per Datenbankabfrage, nicht durch Laden aller Besitzer:innen" | technisch | ADR |
| „Zeit über injizierte `Clock`" | technisch | ADR (vorhanden: ADR-0002) |

**Ebene:** Viele Regeln sind nicht projektspezifisch. „Niemals Tests löschen" gilt im ganzen Unternehmen. Solche Regeln gehören in Instructions auf Unternehmensebene (Org-Instructions, sofern aktiv) oder in das zentrale Repository `as-awesome-copilot`, verteilt per `copilot-sync`. Regeln auf **Nutzerebene** (persönliche Instructions im VS-Code-Profil) wirken in allen deinen Projekten, sind für das Team aber unsichtbar.

**Belege prüfen:** Häufige Befunde, die du mit dem Diff abgleichen solltest: ungenutzter Code nach Planänderung (`countByDate`), Controller-Tests, die den Validator mocken, volle Testsuite nicht gelaufen, neue Dateien untracked.

## Aufgabe B.4 – Regeln umsetzen und prüfen

- `copilot-instructions.md` erscheint in den **Referenzen** der Antwort.
- Der Agent ergänzt nur den einen Test, committet nicht und legt keine Release-Notes an, obwohl der Prompt keine Regeln enthält.

Referenz: [`../phase-3-optimieren/loesung-dateien/.github/copilot-instructions.md`](../phase-3-optimieren/loesung-dateien/.github/copilot-instructions.md)

**Reflexion:** Typisch übersehen ohne Auswertung: deine Antworten auf Rückfragen (fachliche Entscheidungen) und Korrekturen mitten im Chat. Typisch falsche Ebene: „Committe nie selbst" und „Niemals Tests löschen" gehören eher ins Unternehmen, „Antworte kurz" zu dir persönlich.

## Typische Stolperstellen

| Stolperstelle | Was tun |
| --- | --- |
| Export zu groß oder der Agent liest ihn nicht | Zusammenfassung per Skript erzeugen und übergeben: `python3 .github/skills/chat-retro/scripts/summarize_chat.py .chats/phase-2.json > .chats/phase-2.md` |
| Kein Python vorhanden | Prompts aus dem Chat manuell in eine Datei kopieren und auswerten lassen |
| Agent schlägt zu viel vor | „Nur was über diese Session hinaus gilt. Einmalige Anweisungen weglassen." |
| Agent sieht die neuen Dateien nicht | `#changes` im Prompt vergessen oder Dateien untracked → im Prompt nachreichen |
| Export nicht gefunden | Export muss im Workspace liegen (`.chats/`), nicht außerhalb |
| Agent will den Skill über das Skill-Werkzeug laden und scheitert | Mit nur `read`/`search` geht das nicht; `SKILL.md` mit `#file:` anhängen |
| Retro behauptet etwas, das nicht stimmt | Auch der Retro-Agent braucht den Abgleich mit dem Diff. Mindestens eine Aussage selbst nachprüfen (Testlauf 12.11.: „Beide meldeten 27 bestandene Tests" – nur Luna meldete 27, Opus 8 + 1). |
