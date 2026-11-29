# Bonus – Erst die Tests, dann der Code (~30 min) ⭐⭐⭐

> 🔗 **Repositories**
>
> - PetClinicRepository: <https://github.com/IAMDS-GMBH/AOK-GithubCopilot-JAVA-Schulung>
> - AufgabenRepository: <https://github.com/IAMDS-GMBH/AOK-Aufgaben>
>
> Pfadangaben: `PetClinicRepository:pfad/datei` bzw. `AufgabenRepository:pfad/datei` (jeweils ab Wurzel des Repositorys).

*Bonusaufgabe zu Phase 1/2. Nach Aufgabe 2.5, wenn noch Zeit bleibt.*

**🎯 Ziel:** Dasselbe Ticket noch einmal umsetzen, aber in umgekehrter Reihenfolge: zuerst Tests, die die Fachregeln prüfen, dann der Code, der sie erfüllt. Am Ende weißt du, was sich am Ablauf ändert: wo du prüfst, wie viel du dem Agenten überlassen kannst und woran du merkst, dass er fertig ist.

> 💡 **Der Unterschied zu Phase 2:** Dort steuerst du jeden Schritt, weil es kein objektives Ende gibt. Hier legst du das Ende vorher fest: **Alle Tests grün.** Du prüfst am Anfang (die Tests) und am Ende (den Diff), dazwischen darf der Agent selbst iterieren.

## Aufgabe TDD.0 – Startpunkt (~3 min)

Deine Phase-2-Session und ihre Änderungen brauchst du in Phase 3 noch. Deshalb arbeitest du hier in einer **zweiten, frischen Kopie** des PetClinicRepositorys.

- [ ] Öffne die zweite Kopie `uebungsrepo-tdd` (aus dem Übungspaket) in einem **eigenen** IDE-Fenster
- [ ] Kopiere `AufgabenRepository:bonus-tdd/checkpoint/docs/plans/PET-142-plan-tdd.md` nach `PetClinicRepository:docs/plans/PET-142-plan-tdd.md`
- [ ] Überfliege ihn: Was ist anders als beim Referenzplan aus Phase 2?

## Aufgabe TDD.1 – Testliste prüfen (~5 min)

Der Plan enthält eine Testtabelle T1–T10. Aus ihr entstehen gleich die Tests, und gegen diese Tests wird später der Code geschrieben. **Was hier fehlt, prüft niemand.**

- [ ] Lege die Tabelle neben die Fachregeln aus Phase 1 und die Antworten A–H aus Phase 2
- [ ] Prüfe für jede Regel: Gibt es einen Test, der **rot** wird, wenn die Regel falsch umgesetzt ist?
- [ ] Ergänze fehlende Fälle als neue Zeilen **T11, T12, …** direkt in der Tabelle im Plan

> 💡 **Tipp:** Lies Regel 6 Wort für Wort. Jedes Wort darin ist eine Entscheidung, und jede Entscheidung braucht einen Test.

## Aufgabe TDD.2 – Gerüst und rote Tests (~8 min)

- [ ] **Neue** Chat-Session, Modus **Interactive**, Approvals **Manual Permissions**, Modell **GPT-6 Luna**
- [ ] Prompt:

```text
Wir arbeiten nach #file:PET-142-plan-tdd.md.
Regeln:
- Setze nur Schritt 1 und Schritt 2 um und stoppe danach.
- VisitValidator.validate bleibt leer. Schreibe keine Prüflogik.
- Schreibe einen Test pro Zeile der Testtabelle, auch für die ergänzten Zeilen.
- Committe nichts.
Führe danach ./mvnw test -Dtest=VisitValidatorTests aus und berichte, welche Tests rot und welche grün sind.
```

*(Windows: `mvnw.cmd`)*

- [ ] Prüfe das Ergebnis:
  - [ ] Kompiliert alles? (Rot wegen Kompilierfehler zählt nicht.)
  - [ ] Ist `validate` wirklich leer?
  - [ ] Gibt es zu jeder Tabellenzeile genau einen Test mit lesbarem Namen?
- [ ] Trage ein: ____ Tests rot, ____ Tests grün
- [ ] **Welche Tests sind schon grün, obwohl noch keine Logik existiert? Warum?**

> 🛟 **Nicht fertig geworden?** Kopiere `VisitRepository.java`, `VisitValidator.java` und `VisitValidatorTests.java` aus `AufgabenRepository:bonus-tdd/checkpoint/src/` an dieselben Stellen unter `PetClinicRepository:src/`. Öffne die Testdatei aber **erst nach TDD.1**, sie enthält die Lösung der Lücken.

## Aufgabe TDD.3 – Tests einfrieren (~2 min)

Ab jetzt sind die Tests die Spezifikation. Der Agent darf sie nicht mehr ändern.

- [ ] Lies die Testnamen von oben nach unten: Würde jemand aus dem Fachbereich sie verstehen?
- [ ] Prüfe: Gemockt ist nur `VisitRepository`, **nicht** der `VisitValidator` selbst
- [ ] Friere die Tests ein: `git add src/test`

> 💡 `git add` committet nichts. Es merkt sich nur den aktuellen Stand. Danach zeigt `git diff src/test` genau das, was danach an den Tests geändert wurde. Wenn nichts geändert wurde, ist die Ausgabe leer.

## Aufgabe TDD.4 – Grün machen (~7 min)

- [ ] **Neue** Chat-Session (frischer Kontext: Der Agent kennt nur Plan und Tests), Modell **GPT-6 Luna**, Approvals **Manual Permissions**
- [ ] Prompt:

```text
Setze Schritt 3 aus #file:PET-142-plan-tdd.md um.
Die Tests in #file:VisitValidatorTests.java sind die Spezifikation.
Regeln:
- Ändere keine Datei unter src/test.
- Führe ./mvnw test -Dtest=VisitValidatorTests aus und arbeite, bis alle Tests grün sind. Stoppe dann.
- Hältst du einen Test für falsch, ändere ihn nicht, sondern stoppe und frag mich.
- Committe nichts.
```

- [ ] Gib Testläufe und Änderungen an `VisitValidator` frei. **Lehne jede Änderung an Testdateien ab** und notiere sie.
- [ ] Zähle mit: Wie viele Testläufe hat der Agent gebraucht, bis alles grün war?
- [ ] Danach:
  - [ ] Alle Tests: `./mvnw test`
  - [ ] Tests unverändert? `git diff src/test` (muss leer sein)
  - [ ] Nur `VisitValidator` geändert? `git status`

## Aufgabe TDD.5 – Die Tests testen (~3 min)

Grüne Tests sagen nur etwas, wenn sie auch rot werden können.

- [ ] Baue in `VisitValidator` **von Hand** einen Fehler ein, zum Beispiel:
  - die Sonntagsprüfung auskommentieren, oder
  - beim Notfall `startsWith` durch `contains` ersetzen
- [ ] `./mvnw test -Dtest=VisitValidatorTests`: Welcher Test wird rot? Wird überhaupt einer rot?
- [ ] Änderung rückgängig machen (Strg+Z) und noch einmal prüfen, dass alles grün ist

## Aufgabe TDD.6 – Vergleichen (~3 min)

| | Phase 2 (Tests zuletzt) | Bonus (Tests zuerst) |
| --- | --- | --- |
| Prompts an den Agenten (Umsetzung) | | |
| Deine Eingriffe | | |
| Rückfragen des Agenten | | |
| Stille Entscheidungen, die du erst später gefunden hast | | |
| Wollte der Agent Tests ändern? | | |
| Credits (Tests + Umsetzung) | | |

> 📝 **Reflexion:**
>
> - Wann hast du über die Notfall-Regel nachgedacht: vor dem Code oder danach?
> - Wo lag deine Prüfarbeit in Phase 2 und wo hier?
> - Wäre TDD.4 auch mit **Autopilot** vertretbar? Was müsste dafür sicher sein?
> - Was passiert, wenn derselbe Agent Tests **und** Code in einer Session schreibt?

---

➡️ Ergebnis: eine geprüfte Testliste, eingefrorene Tests, ein `VisitValidator`, der sie erfüllt, und ein Vergleich, was sich gegenüber Phase 2 am Ablauf geändert hat. Nichts committen.
