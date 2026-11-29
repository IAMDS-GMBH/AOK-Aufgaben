# Bonus – Vorher-Nachher: Review ohne Agent und Skill (~10 min) ⭐⭐

> 🔗 **Repositories**
>
> - PetClinicRepository: <https://github.com/IAMDS-GMBH/AOK-GithubCopilot-JAVA-Schulung>
> - AufgabenRepository: <https://github.com/IAMDS-GMBH/AOK-Aufgaben>
>
> Pfadangaben: `PetClinicRepository:pfad/datei` bzw. `AufgabenRepository:pfad/datei` (jeweils ab Wurzel des Repositorys).

*Bonusaufgabe für Phase 3. Nach Aufgabe 3.4, wenn noch Zeit bleibt.*

**🎯 Ziel:** Sehen, was der Review-Agent mit seinem Skill gegenüber einem „normalen" Review-Prompt leistet – bei **gleichem Code-Stand** und **gleichen Eingaben**.

## Vorbereitung

- [ ] Code-Stand aus 3.4 unverändert lassen (nichts committen, nichts ändern). Hast du 3.7 schon gemacht, hole ihn mit `git stash pop` zurück
- [ ] Dein Ergebnis aus 3.4 (Review 2) liegt bereit

### Aufgabe BR.1 – Review ohne Agent und Skill (~5 min)

- [ ] **Neue** Chat-Session, Standard-Agent (**nicht** `review`), Modus **Interactive**, Modell **GPT-6 Luna**, Approvals **Manual Permissions**
- [ ] Gleicher Prompt wie in 3.1:

```text
Prüfe die Umsetzung von #file:PET-142.md gegen #file:.review/PET-142-akzeptanzkriterien.md
und den Plan #file:PET-142-plan.md. Meine Änderungen: #search/changes
```

- [ ] Lehne Dateiänderungen ab, falls der Agent „gleich korrigieren" will (Notiere, dass er es wollte!)
- [ ] Schau in die **Referenzen**: Wurde der Skill `anforderungs-review` trotzdem geladen? (Dann hat seine `description` gegriffen – auch ein Ergebnis.)

### Aufgabe BR.2 – Vergleichen (~5 min)

| Kriterium | Ohne Agent und Skill | Mit `review` (3.4) |
| --- | --- | --- |
| Klares Urteil (freigeben / nacharbeiten / zurück)? | | |
| Jedes Akzeptanzkriterium einzeln bewertet? (von 8 + 4 RB) | | |
| Belege mit Datei/Zeile oder Test? | | |
| Tests selbst ausgeführt? | | |
| Testqualität bewertet (Mocks vs. Verhalten)? | | |
| Unverlangtes / Reste geprüft? | | |
| Wollte Dateien ändern? | | |
| Credits | | |

> 📝 **Reflexion:**
>
> - Was hat der Skill beigetragen, was das Modell nicht von selbst gemacht hat?
> - Welche Teile des Skills würdet ihr für eure eigenen Reviews übernehmen?
> - **Variante (optional):** Gleicher Standard-Agent, aber **ohne** Akzeptanzkriterien im Prompt. Wird die Notfall-Regel noch geprüft?

---

➡️ Ergebnis: eine Vorher-Nachher-Tabelle, die zeigt, was Agent und Skill am Review ändern.
