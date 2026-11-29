# Phase 3 – Optimieren mit Review-Agent & Skills (~75 min) ⭐⭐⭐

> 🔗 **Repositories**
>
> - PetClinicRepository: <https://github.com/IAMDS-GMBH/AOK-GithubCopilot-JAVA-Schulung>
> - AufgabenRepository: <https://github.com/IAMDS-GMBH/AOK-Aufgaben>
>
> Pfadangaben: `PetClinicRepository:pfad/datei` bzw. `AufgabenRepository:pfad/datei` (jeweils ab Wurzel des Repositorys).

**🎯 Ziel:** Die Umsetzung von einem zweiten Agenten mit frischem Kontext gegen die Anforderungen prüfen lassen und klären, welches Wissen dauerhaft wohin gehört: als Instruction, Skill, Agent oder ADR, auf Nutzer-, Repository- oder Unternehmensebene.

## Vorbereitung (~2 min)

- [ ] **Nichts committen.** Dein Stand aus Phase 2 bleibt als Änderung im Arbeitsverzeichnis, das Review prüft genau diese Änderungen.
- [ ] Kopiere den Ordner `AufgabenRepository:phase-3-optimieren/checkpoint/.github` nach `PetClinicRepository:.github`. Er enthält:
  - den Agenten `review` (`PetClinicRepository:.github/agents/review.agent.md`)
  - den Skill `anforderungs-review` (`PetClinicRepository:.github/skills/anforderungs-review/SKILL.md`)
- [ ] Kopiere den Ordner `AufgabenRepository:phase-3-optimieren/checkpoint/.review` nach `PetClinicRepository:.review`. Er enthält die **Akzeptanzkriterien** des Fachbereichs (`PetClinicRepository:.review/PET-142-akzeptanzkriterien.md`). Der Ordner ist von Git ausgeschlossen und erscheint nicht in deinen Änderungen.

---

## Teil A – Review mit frischem Kontext (~25 min)

> 💡 **Warum ein eigener Agent?** Wer umgesetzt hat, prüft gegen das, was er selbst verstanden hat. Der Review-Agent startet ohne deinen Chat und kennt nur Ticket, Akzeptanzkriterien, Plan und den tatsächlichen Code.

### Aufgabe 3.1 – Review starten (~8 min)

- [ ] **Neue** Chat-Session, im Agent-Picker **`review`** wählen, Approvals **Manual Permissions**
- [ ] Prompt:

```text
Prüfe die Umsetzung von #file:PET-142.md gegen #file:.review/PET-142-akzeptanzkriterien.md
und den Plan #file:PET-142-plan.md. Meine Änderungen: #search/changes
```

- [ ] Bestätige nur die Terminal-Befehle, die der Agent laut seiner Datei ausführen darf (`git status`, `git diff`, `./mvnw test`). Alles andere ablehnen.
- [ ] Sieh dir an: Welches Modell und welche Tools nutzt der Agent? Erscheint der Skill `anforderungs-review` in den **Referenzen**?

### Aufgabe 3.2 – Befunde bewerten (~5 min)

- [ ] Wie lautet das **Urteil** (freigeben / nacharbeiten / zurück an die Planung)?
- [ ] Prüfe mindestens **einen** Befund selbst nach: Stimmt der Beleg (Datei, Zeile, Test)?
- [ ] Ordne jeden Befund ein:

| # | Befund (kurz) | Treffer oder Fehlalarm? | Beheben? (ja / nein / später) |
| --- | --- | --- | --- |
| | | | |
| | | | |
| | | | |

> 💡 Ein Kriterium mit Status **„erfüllt"**, aber nur einem Test, der einen Mock prüft, ist kein Beleg. Achte auf die Spalte „Beleg (Test)".

### Aufgabe 3.3 – Korrekturrunde (~7 min)

- [ ] Wechsle zurück in deine **Umsetzungs-Session aus Phase 2** (dort gelten deine Regeln noch)
- [ ] Gib nur die Befunde weiter, die du beheben willst:

```text
Ein Review hat diese Befunde ergeben:
<Befunde aus 3.2 einfügen>
Behebe nur diese Befunde und stoppe danach. Passe keine Tests an, nur damit sie grün werden.
```

- [ ] Prüfe die Änderungen wie in Phase 2, bevor du sie behältst

> 💡 Nur **eine** Korrekturrunde. Bleiben danach blockierende Befunde, entscheidest du, nicht der Agent.

### Aufgabe 3.4 – Erneut prüfen (~5 min)

- [ ] **Neue** Chat-Session, Agent **`review`**, gleicher Prompt wie in 3.1
- [ ] Vergleiche:

| | Review 1 (3.1) | Review 2 (3.4) |
| --- | --- | --- |
| Urteil | | |
| Kriterien erfüllt (von 8) | | |
| Blockierende Befunde | | |
| Neue Befunde durch die Korrektur? | – | |
| Tests ausgeführt / fehlgeschlagen | | |
| Credits | | |

> 📝 **Reflexion:**
>
> - Welcher Befund wäre dir beim eigenen Durchsehen in Phase 2 entgangen?
> - Welche Befunde gelten nur für dieses Ticket (→ Akzeptanzkriterien), welche zeigen Fachwissen, das beim Umsetzen grundsätzlich gefehlt hat (→ Fachregeln in Teil B)?
> - Warum eine **neue** Session für das zweite Review, statt den Reviewer weiterzufragen?

---

## Teil B – Wissen auffindbar machen (~30 min)

### Aufgabe 3.5 – Wissenslandkarte (~10 min, gemeinsam)

- [ ] Wir ordnen die **Wissenskarten** gemeinsam an der Folie ein und diskutieren: Wo liegt das Wissen? Welcher Mechanismus? Wann im Arbeitsablauf wird es gebraucht?

### Aufgabe 3.6 – Fachregeln auffindbar machen (~10 min)

Erinnerung: In Phase 1 hat **kein** Modell die Notfall-Regel gefunden. Sie stand nirgends im Repository.

- [ ] Kopiere die Ordner `AufgabenRepository:phase-3-optimieren/checkpoint/docs/adr` und `AufgabenRepository:phase-3-optimieren/checkpoint/docs/fachregeln` nach `PetClinicRepository:docs/`:
  - `PetClinicRepository:docs/adr/`: zwei Architekturentscheidungen
  - `PetClinicRepository:docs/fachregeln/`: das Regelwerk des Fachbereichs, eine Übersicht (`README.md`) und das Dokument `besuche.md` mit den Regeln aus Phase 1
- [ ] Ergänze in `PetClinicRepository:docs/fachregeln/besuche.md` unter **Klärungen aus Rückfragen** die fachlichen Antworten aus Phase 2 (z. B. C, F, G). Unterscheide: Was gilt für **alle** Besuche (→ Fachregel)? Was gilt nur für dieses Ticket (→ bleibt in den Akzeptanzkriterien)?
- [ ] Lege `PetClinicRepository:.github/skills/fachregeln/SKILL.md` an, gern mit Copilots Hilfe. Der Skill enthält **keine Regeln**, sondern sagt, wo sie stehen und wie man sie nutzt:
  - Übersicht `docs/fachregeln/README.md` lesen und passende Dokumente nach Thema und Stichworten wählen
  - Regeln mit Nummer (z. B. FR-5) in Plan, Tests oder Review übernehmen
  - Nichts gefunden? Nachfragen statt annehmen
- [ ] Achte auf die **`description`** im Kopf des Skills: Sie entscheidet, wann der Skill geladen wird. Nenne die Begriffe, unter denen jemand danach suchen würde (Fachregel, Fachbereich, Besuch, Termin, Buchung, Visit …)
- [ ] Lege `PetClinicRepository:.github/copilot-instructions.md` an (oder ergänze sie) mit zwei Hinweisen:

```markdown
## Projektwissen
- Architekturentscheidungen stehen in `docs/adr/`. Lies sie, bevor du einen Plan erstellst.
- Fachregeln stehen in `docs/fachregeln/`. Nutze den Skill `fachregeln`, um die passenden Dokumente zu finden.
```

> 💡 **Warum stehen die Regeln im Dokument und nicht im Skill?** Der Fachbereich pflegt seine Regeln an einer Stelle, die auch Menschen lesen. Der Skill bleibt gleich, wenn neue Themen dazukommen: Er weiß, *wo* er suchen muss, nicht *was* drinsteht.

> 🔌 **Ausblick: Fachregeln in Confluence oder Jira.** Liegt euer Fachbereichsreglement in Confluence oder stehen Fachentscheidungen in Jira, hinterlegt ihr einen MCP-Server in `.vscode/mcp.json` (Atlassian Cloud: offizieller Rovo MCP Server; Server/Data Center: z. B. Community-Server `mcp-atlassian`, nur lesend). Der Skill bekommt dann einen Abschnitt, *wo* er dort sucht: Bereich, Labels, Komponente. Beispiel: `AufgabenRepository:phase-3-optimieren/loesung-dateien/.vscode/mcp.json` und der letzte Abschnitt im Referenz-Skill. Nicht Teil der Übung.

### Aufgabe 3.7 – Noch einmal planen, diesmal günstig (~10 min)

- [ ] **Erst den Phase-2-Stand beiseitelegen.** Sonst findet Luna deine fertige Umsetzung und den Referenzplan im Repository und beschreibt nur noch, was schon da ist. Im Terminal des PetClinicRepositorys:

```bash
git stash push -u -m "Phase-2-Stand" src docs/plans
git status
```

- [ ] Prüfe mit `git status`: Unter `src/` und `docs/plans/` ist nichts mehr geändert. Neu sind nur noch `docs/adr/`, `docs/fachregeln/`, `.github/copilot-instructions.md`, `.github/skills/fachregeln/` sowie der in der Vorbereitung kopierte Review-Agent (`.github/agents/review.agent.md`, `.github/skills/anforderungs-review/`). Die bleiben, die braucht Luna bzw. der Review-Agent.
- [ ] Neue Session, Modus **Plan**, Modell **GPT-6 Luna**
- [ ] Am Ende **nur „Approve Plan Only"** klicken. Nicht „Implement with Autopilot" (bei Luna die Standard-Schaltfläche, also nicht einfach Enter drücken). Hier wird nur geplant.
- [ ] Gleicher Prompt wie in Phase 1:

```text
/plan Erstelle einen Umsetzungsplan für #file:PET-142.md
```

- [ ] Vergleiche mit Lauf A aus Phase 1:

| Kriterium | Phase 1, Lauf A (Luna) | Phase 3 (Luna + Harness) |
| --- | --- | --- |
| Notfall-Regel enthalten? | | |
| Fachregeln aus Phase 1 abgedeckt (von 4) | | |
| Formular- oder JavaScript-Prüfungen vorgeschlagen? | | |
| `Clock` / `isNew()` berücksichtigt? | | |
| Skill `fachregeln` geladen und `besuche.md` gelesen? (Referenzen) | | |
| Weitere geladene Instructions und ADRs (Referenzen) | | |
| Credits | | |

> 📝 **Reflexion:**
>
> - Was hat das günstige Modell jetzt gewusst, das vorher nicht einmal das starke Modell wusste?
> - Welches Wissen aus eurem Team gehört in ein Fachregel-Dokument, welches in ein ADR, welches in eine Instruction? Wo liegt euer Fachbereichsreglement heute (Repository, Confluence, Jira, Köpfe)?
> - Wer pflegt das, und wie kommt es in alle Repositories?

- [ ] Danach den Phase-2-Stand zurückholen (z. B. für die Bonusaufgaben): `git stash pop`

---

➡️ Ergebnis dieser Phase: eine geprüfte und korrigierte Umsetzung mit belegtem Review, auffindbare Fachregeln mit Such-Skill und ein Plan, der zeigt, was ein günstiges Modell mit gutem Harness leistet.

⭐ **Zeit übrig?** Bonusaufgaben: `AufgabenRepository:bonus-review-ohne-skill/aufgabe.md` (Vorher-Nachher: Review ohne Agent und Skill) · `AufgabenRepository:bonus-retro-agent/aufgabe.md` (Was hast du beigesteuert?)
