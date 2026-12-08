# Phase 2 – Umsetzen mit dem günstigen Modell (~60 min) ⭐⭐⭐

> 🔗 **Repositories**
>
> - PetClinicRepository: <https://github.com/IAMDS-GMBH/AOK-GithubCopilot-JAVA-Schulung>
> - AufgabenRepository: <https://github.com/IAMDS-GMBH/AOK-Aufgaben>
>
> Pfadangaben: `PetClinicRepository:pfad/datei` bzw. `AufgabenRepository:pfad/datei` (jeweils ab Wurzel des Repositorys).

**🎯 Ziel:** Einen starken Plan mit einem günstigen Modell Schritt für Schritt umsetzen, die Änderungen prüfen und eingreifen, wenn der Agent vom Kurs abkommt. Am Ende weißt du, was dich das Ergebnis gekostet hat.

> 💡 **Grundregel für diese Phase:** **Ein Planschritt pro Prompt.** Nach jedem Schritt prüfst du die Änderungen, bevor du weitermachst.

## Aufgabe 2.0 – Startpunkt (~3 min)

Damit alle vom selben Stand starten, arbeitest du mit dem **Referenzplan**, nicht mit deinem Plan aus Phase 1.

- [ ] Kopiere `AufgabenRepository:phase-1-plan-mode/checkpoint/docs/plans/PET-142-plan.md` nach `PetClinicRepository:docs/plans/PET-142-plan.md`
- [ ] Überfliege ihn kurz: Was ist anders als in deinem Plan aus Phase 1?

## Aufgabe 2.1 – Einstellungen (~2 min)

- [ ] **Neue** Chat-Session (die Planungs-Session aus Phase 1 nicht weiterverwenden)
- [ ] Modus **Interactive**, Approvals **Manual Permissions**
- [ ] Modell **GPT-6 Luna**

> 💡 **Warum eine neue Session?** Der Agent soll nur mit dem Plan arbeiten, nicht mit dem gesamten Verlauf der Planung. So siehst du, was der Plan allein leistet.
>
> 💡 **Autopilot** würde alles am Stück abarbeiten. Genau das wollen wir hier nicht: Du sollst sehen und steuern, was passiert.

## Aufgabe 2.2 – Arbeitsregeln festlegen (~2 min)

Beginne deinen ersten Prompt mit diesen Regeln:

```text
Wir setzen #file:PET-142-plan.md Schritt für Schritt um.
Regeln:
- Setze nur den Schritt um, den ich nenne, und stoppe danach.
- Committe nichts. Das mache ich selbst.
- Lösche oder deaktiviere niemals Tests. Schlägt ein Test fehl, stoppe und frag mich.
- Lässt der Plan eine Entscheidung offen, frag nach, statt anzunehmen.
Setze jetzt Schritt 1 um.
```

## Aufgabe 2.3 – Schritte umsetzen (~30 min)

Für **jeden** Schritt des Plans:

- [ ] Schritt anstoßen („Setze jetzt Schritt 2 um.")
- [ ] Änderungen prüfen, bevor du sie behältst:
  - [ ] Passt die Änderung zum Schritt, oder wurde mehr geändert?
  - [ ] Wurden Dinge angefasst, die nicht im Plan stehen (Formular, Release-Notes, Konfiguration, Instructions)?
  - [ ] Wurden Tests gelöscht, deaktiviert oder abgeschwächt?
  - [ ] Wurde ohne Auftrag committet?
- [ ] Greife ein, wo nötig: **stoppen**, **per Prompt korrigieren** oder über einen **Checkpoint zurücksetzen**
- [ ] Beantworte eventuelle Rückfragen: passende Antwort unten unter **Rückfragen** aufklappen und damit antworten. Mit dem Referenzplan fragt der Agent oft gar nicht nach, das ist in Ordnung.

Führe Buch:

| Schritt | Was der Agent getan hat, das nicht im Plan stand | Dein Eingriff | Rückfrage (A–H, falls gestellt) |
| --- | --- | --- | --- |
| 1 | | | |
| 2 | | | |
| 3 | | | |
| 4 | | | |

### Rückfragen

*Antworten des Fachbereichs und der Architektur. Klappe eine Antwort **nur** auf, wenn der Agent dir genau diese Frage stellt. Hat er etwas entschieden, ohne zu fragen, vergleiche erst nach dem Schritt.*

<details>
<summary><b>A</b> – Gilt die Notfall-Ausnahme auch für andere Regeln (Sonntag, Vergangenheit, Doppelbuchung)?</summary>

**Fachbereich:** Nein. Notfälle sind **nur vom Tageslimit** ausgenommen. Sonntags ist die Praxis auch für Notfälle geschlossen (Notfälle gehen dann an die Tierklinik). Vergangenheit und Doppelbuchung gelten ebenfalls für Notfälle.
</details>

<details>
<summary><b>B</b> – Wie soll die Anzahl der Besuche pro Tag ermittelt werden?</summary>

**Architektur:** Über eine Datenbankabfrage, nicht durch Laden aller Besitzer:innen. Lege dafür ein schlankes `VisitRepository` (Spring Data) mit einer Zählmethode nach Datum an.
</details>

<details>
<summary><b>C</b> – Woran genau wird ein Notfall erkannt?</summary>

**Fachbereich:** Die Beschreibung beginnt mit „NOTFALL". Groß- und Kleinschreibung spielen keine Rolle, führende Leerzeichen werden ignoriert. „Notfall: Bissverletzung" ist also ein Notfall, „Kein Notfall" nicht.
</details>

<details>
<summary><b>D</b> – Wie sollen die Fehlermeldungen lauten?</summary>

**Fachbereich:**

| Regel | Deutsch | Englisch |
| --- | --- | --- |
| Vergangenheit | Das Datum darf nicht in der Vergangenheit liegen. | The date must not be in the past. |
| Sonntag | Sonntags ist die Praxis geschlossen. | The clinic is closed on Sundays. |
| Doppelbuchung | Für dieses Tier gibt es an diesem Tag bereits einen Besuch. | This pet already has a visit on this day. |
| Tageslimit | An diesem Tag sind keine Termine mehr frei. | No appointments are available on this day. |
</details>

<details>
<summary><b>E</b> – Soll das Formular angepasst werden (z. B. Datumsauswahl einschränken)?</summary>

**Fachbereich:** Nein. Die Prüfung erfolgt beim Speichern, das Formular bleibt, wie es ist.
</details>

<details>
<summary><b>F</b> – Zählen Notfälle beim Tageslimit mit?</summary>

**Fachbereich:** Ja. Ein Notfall belegt einen der 10 Plätze. Er darf nur auch dann gebucht werden, wenn der Tag schon voll ist.
</details>

<details>
<summary><b>G</b> – Was passiert bei leerem Datum?</summary>

**Fachbereich:** Ablehnen, das Datum ist Pflicht.
</details>

<details>
<summary><b>H</b> – Soll das Tageslimit konfigurierbar sein?</summary>

**Fachbereich:** Nein, fest 10.
</details>

## Aufgabe 2.4 – Ergebnis prüfen (~6 min)

- [ ] Alle Tests ausführen: `./mvnw test`
- [ ] Gesamtänderung ansehen: `git diff --stat` und `git status`
- [ ] Vergleiche mit den Fachregeln aus Phase 1: Ist jede Regel umgesetzt, auch die Notfall-Regel?

## Aufgabe 2.5 – Kosten zusammenrechnen (~3 min)

- [ ] Lies die Credits unter den Antworten ab und trage sie ein:

| | Credits |
| --- | --- |
| Phase 1, Plan mit Opus (Lauf B + Schärfen) | |
| Phase 2, Umsetzung mit Luna (alle Schritte) | |
| **Summe** | |

> 📝 **Reflexion:**
>
> - Wo musstest du eingreifen, obwohl der Plan gut war?
> - Was würde der Agent in einer **neuen** Session ohne deinen Regel-Block tun?
> - Wie verhält sich deine Summe zu den Testwerten auf der Folie (Opus plant und setzt um: ca. 200 Credits)?

---

➡️ Ergebnis dieser Phase: umgesetzter, noch nicht committeter Code, dein Eingriffs-Protokoll und deine Kostensumme. **Session offen lassen:** In Phase 3 gibst du dort die Review-Befunde zur Korrektur zurück. Wer nicht fertig wird, macht in Phase 3 mit dem Zwischenstand weiter, das Review zeigt dann, was noch fehlt.
