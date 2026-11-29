# Bonus – Retro-Agent: Aus dem eigenen Chat lernen (~25 min) ⭐⭐⭐

> 🔗 **Repositories**
>
> - PetClinicRepository: <https://github.com/IAMDS-GMBH/AOK-GithubCopilot-JAVA-Schulung>
> - AufgabenRepository: <https://github.com/IAMDS-GMBH/AOK-Aufgaben>
>
> Pfadangaben: `PetClinicRepository:pfad/datei` bzw. `AufgabenRepository:pfad/datei` (jeweils ab Wurzel des Repositorys).

*Bonusaufgabe für Phase 3. Nur, wenn in der Phase noch Zeit bleibt.*

**🎯 Ziel:** Nicht der Code wird geprüft, sondern die Zusammenarbeit: Was hast du in deiner Umsetzungs-Session beigesteuert, das über diese Session hinaus gilt, und wo gehört es dauerhaft hin (Instruction, Skill oder ADR)?

> Der Review-Agent aus Phase 3 fragt: **Erfüllt der Code die Anforderungen?**
> Der Retro-Agent fragt: **Was weiß die nächste Session nicht, was du heute eingebracht hast?**

## Vorbereitung (~1 min)

- [ ] **Nichts committen.** Dein Stand aus Phase 2 (ggf. mit Korrekturen aus dem Review) bleibt als Änderung im Arbeitsverzeichnis.
- [ ] Kopiere den Ordner `AufgabenRepository:bonus-retro-agent/checkpoint/.github` nach `PetClinicRepository:.github` (vorhandene Ordner zusammenführen, nichts ersetzen). Er enthält:
  - den Agenten `retro` (`PetClinicRepository:.github/agents/retro.agent.md`)
  - den Skill `chat-retro` (`PetClinicRepository:.github/skills/chat-retro/`)

---

### Aufgabe B.1 – Chat exportieren (~3 min)

- [ ] Öffne deine Umsetzungs-Session aus Phase 2
- [ ] Befehlspalette → **„Chat: Export Chat..."** → speichern als `PetClinicRepository:.chats/phase-2.json`
- [ ] Die Datei **nicht** committen

### Aufgabe B.2 – Retro-Agent laufen lassen (~7 min)

- [ ] Neue Chat-Session, im Agent-Picker **`retro`** wählen
- [ ] Prompt:

```text
Werte #file:.chats/phase-2.json aus. Vergleiche mit dem Plan #file:PET-142-plan.md
und meinen Änderungen #search/changes. Was habe ich beigesteuert, das über diese Session hinaus gilt?
```

- [ ] Sieh dir an, welches Modell und welche Tools der Agent nutzt. Warum ist er auf Lesen beschränkt?

> 💡 Auch ein gut gelaufener Chat liefert Ergebnisse: deinen Regel-Block, deine Antworten auf Rückfragen und deine Korrekturen. Genau dieses Wissen fehlt in der nächsten Session.

### Aufgabe B.3 – Vorschläge bewerten (~5 min)

- [ ] Gehe die Vorschläge durch. Für jeden: **übernehmen**, **anders einordnen** oder **verwerfen**?
- [ ] Stimmt das **Ziel**? Arbeitsregel → Instruction · fachliche Entscheidung → Skill · technische Entscheidung → ADR
- [ ] Stimmt die **Ebene**? Gehört „Committe nie selbst" ins Repository oder ins ganze Unternehmen?
- [ ] Stimmen die Belege? Prüfe mindestens eine Aussage der Retro selbst nach.
- [ ] Vergleiche mit dem Review aus Phase 3: Welche Befunde hat **nur** die Retro geliefert?

| Vorschlag | Entscheidung | Ziel (Instruction / Skill / ADR) | Ebene |
| --- | --- | --- | --- |
| | | | |
| | | | |
| | | | |

### Aufgabe B.4 – Regeln umsetzen und prüfen (~10 min)

- [ ] Trage die Vorschläge mit Ziel **Instruction** und Ebene **Repository** in `PetClinicRepository:.github/copilot-instructions.md` ein
- [ ] Fachliche Entscheidungen (Ziel **Skill**) ergänzen die Klärungen in `PetClinicRepository:docs/fachregeln/besuche.md`, falls du die Fachregeln in Phase 3 schon kopiert hast
- [ ] Neue Session, Modus **Interactive**, Modell **GPT-6 Luna**, **ohne** Regeln im Prompt:

```text
Ergänze in VisitValidatorTests einen Test, der prüft, dass ein Besuch genau ein Jahr in der Zukunft erlaubt ist.
```

- [ ] Prüfe:
  - [ ] Erscheint `copilot-instructions.md` in den **Referenzen** der Antwort?
  - [ ] Hält sich der Agent an deine Regeln (kein Commit, nur diese Aufgabe, keine Release-Notes)?

> 📝 **Reflexion:**
>
> - Welche Regel hättest du ohne die Auswertung nicht aufgeschrieben?
> - Welche Regel gehört eigentlich nicht ins Repository, sondern zu dir persönlich oder ins Unternehmen?
> - Review-Agent und Retro-Agent: Wann im Arbeitsablauf setzt ihr welchen ein?

---

➡️ Ergebnis: bewertete Retro-Vorschläge und eine `copilot-instructions.md`, die in der nächsten Session ohne Regel-Block im Prompt wirkt.
