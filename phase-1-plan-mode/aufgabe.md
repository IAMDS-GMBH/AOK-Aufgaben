# Phase 1 – Planen mit Plan Mode (~45 min) ⭐⭐

> 🔗 **Repositories**
>
> - PetClinicRepository: <https://github.com/IAMDS-GMBH/AOK-GithubCopilot-JAVA-Schulung>
> - AufgabenRepository: <https://github.com/IAMDS-GMBH/AOK-Aufgaben>
>
> Pfadangaben: `PetClinicRepository:pfad/datei` bzw. `AufgabenRepository:pfad/datei` (jeweils ab Wurzel des Repositorys).

**🎯 Ziel:** Den Ablauf Plan → Prüfen → Freigeben erleben, sehen, was zwei Modelle beim Planen unterschiedlich machen, und merken, welche Informationen nur du beisteuern kannst.

> 💡 **Grundregel für diese Phase:** Es wird **nichts umgesetzt**. Jede Planung endet mit **„Approve Plan Only"** (bzw. ohne „Start Implementation").

## Vorbereitung

- [ ] Öffne in VS Code **nur** den Ordner des PetClinicRepositorys und schließe alle Editor-Tabs
- [ ] Lies das Ticket `PetClinicRepository:docs/tickets/PET-142.md`
- [ ] Lies die Fachregeln unten. **Du bist heute der Fachbereich.**

## 📋 Fachregeln zu PET-142

*Was hier steht, ist verbindlich. In echten Projekten sind es oft dutzende Regeln, für die Übung reichen vier.*

| Nr. | Fachregel |
| --- | --- |
| 1 | Besuche in der Vergangenheit sind nicht erlaubt. Ein Besuch für **heute** ist erlaubt. |
| 2 | Doppelbuchung bedeutet: Dasselbe Tier hat am selben Tag bereits einen Besuch. |
| 3 | Pro Tag sind maximal **10 Besuche für die gesamte Praxis** möglich. |
| 4 | **Notfälle** dürfen trotz erreichtem Tageslimit gebucht werden. Ein Notfall ist ein Besuch, dessen Beschreibung mit „NOTFALL" beginnt. Alle anderen Regeln gelten auch für Notfälle. |

> 📏 **Spielregel für Lauf A und B:**
>
> - Beantworte nur, was Copilot fragt, mit den Angaben aus dieser Tabelle. Erzähle nichts von dir aus, auch nicht bei Fragen wie „Gibt es weitere Regeln?".
> - Fragt Copilot etwas, das **nicht** in der Tabelle steht: „Ist fachlich offen, bitte als offenen Punkt im Plan festhalten."
> - Erst in Aufgabe 1.3 nutzt du die Tabelle aktiv, um den Plan zu prüfen.

## Aufgabe 1.1 – Lauf A: günstiges Modell (~7 min)

- [ ] Neue Chat-Session, Modus **Plan**, Modell **GPT-6 Luna**
- [ ] Übergib das Ticket:

```text
/plan Erstelle einen Umsetzungsplan für #file:PET-142.md
```

- [ ] Beantworte Rückfragen nach der Spielregel
- [ ] Trage deine Beobachtungen in die Tabelle unten ein (Spalte Lauf A)

## Aufgabe 1.2 – Lauf B: starkes Modell (~10 min)

- [ ] **Neue** Chat-Session, Modus **Plan**, Modell **Claude Opus 5.5**
- [ ] Gleicher Prompt wie in Lauf A
- [ ] Beantworte Rückfragen nach der Spielregel
- [ ] Trage deine Beobachtungen ein (Spalte Lauf B)

Trage pro Fachregel ein: **F** = Copilot hat danach gefragt · **P** = steht nur als Annahme oder offener Punkt im Plan · **–** = fehlt

| | Lauf A (Luna) | Lauf B (Opus) | Nach 1.3 |
| --- | :---: | :---: | :---: |
| Regel 1 – Vergangenheit / heute | | | |
| Regel 2 – Doppelbuchung | | | |
| Regel 3 – Tageslimit | | | |
| Regel 4 – Notfall | | | |
| Anzahl Rückfragen | | | |
| Credits (stehen unter der Antwort) | | | |

> 📝 **Reflexion:**
>
> - Haben beide Modelle dieselben Lücken im Ticket erkannt? Was hat jedes damit gemacht?
> - Welche Regel kam in **keinem** Lauf zur Sprache? Warum nicht?

## Aufgabe 1.3 – Plan prüfen und schärfen (~8 min)

Arbeite mit dem Plan aus **Lauf B** weiter. Du musst dafür den Code nicht kennen. Prüfe nur drei Dinge:

- [ ] **Vollständig?** Sind alle vier Fachregeln von oben im Plan?
- [ ] **Nur das Verlangte?** Steht etwas im Plan, das niemand verlangt hat (z. B. Konfigurationsoptionen, Release-Notes, Dokumentation, Formularänderungen)?
- [ ] **Prüfbar?** Ist zu jedem Schritt klar, woran man erkennt, dass er fertig ist (z. B. Tests)?

- [ ] Gib dein Ergebnis als **Feedback** zum Plan zurück (Review-Plan-Karte oder als nächste Nachricht): Fehlendes ergänzen, Unverlangtes streichen
- [ ] Wenn der Plan passt: **„Approve Plan Only"**
- [ ] Trage die Spalte „Nach 1.3" in der Tabelle ein

Dein Feedback:

```text
<DEIN FEEDBACK>
```

> 📝 **Reflexion:**
>
> - Was war hier deine Arbeit, was die von Copilot?
> - Was hätte ein Agent ohne deine Ergänzung gebaut?

---

➡️ Ergebnis dieser Phase: ein mit dem starken Modell erstellter und von dir geschärfter Plan. In Phase 2 arbeiten alle mit dem **Referenzplan**, damit alle vom selben Stand starten. Vergleiche ihn kurz mit deinem.
