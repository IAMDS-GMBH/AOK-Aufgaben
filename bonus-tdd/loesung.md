# Bonus – Erst die Tests, dann der Code · Lösung

*Testdatei und Referenzimplementierung wurden mit einem Ersatz-Harness ohne Spring/Maven geprüft: Gerüst 7 grün / 10 rot, Referenz 17/17 grün, alle Fehlervarianten unten werden erkannt. `./mvnw test` im Realtest bestätigen. Werte zu Agentenverhalten und Credits sind Erwartungen.*

## TDD.1 – Lücken in der Testliste

T1–T10 decken jede Regel mit mindestens einem Fall ab. Die **Notfall-Erkennung** (Antwort C) wird aber nur mit genau einer Schreibweise (`NOTFALL …`) geprüft. Was fehlt:

| # | Gegeben | Erwartet | Warum nötig |
| --- | --- | --- | --- |
| T11 | „Notfall: Bissverletzung", 10 Besuche | kein Fehler | „Groß-/Kleinschreibung egal" |
| T12 | „   notfall …", 10 Besuche | kein Fehler | „führende Leerzeichen ignoriert" |
| T13 | „Kein Notfall, nur Kontrolle", 10 Besuche | `visit.date.fullyBooked` | „**beginnt** mit" |
| T14 | Notfall gestern / Notfall als Doppelbuchung | `past` / `duplicate` | „**nur** vom Tageslimit ausgenommen" (T10 prüft nur Sonntag) |
| T15 | Sonntag in der Vergangenheit | nur `visit.date.past` | „stoppt beim ersten Fehler" |

**Welche Fehler mit T1–T10 allein durchrutschen** (geprüft):

| Fehler in der Umsetzung | mit T1–T10 | mit T11–T15 |
| --- | --- | --- |
| Notfall nur in Großbuchstaben erkannt | ❌ unentdeckt | ✅ T11, T12 |
| Führende Leerzeichen nicht entfernt | ❌ unentdeckt | ✅ T12 |
| `contains` statt `startsWith` | ❌ unentdeckt | ✅ T13 |
| Sonntagsprüfung fehlt | ✅ T4, T10 | ✅ |
| `isNew()` nicht beachtet (Selbstkollision) | ✅ T3, T6, T7, T9 … | ✅ |
| Limit `>` statt `>=` | ✅ T8 | ✅ T8, T13 |
| Notfall von **allen** Regeln ausgenommen | ✅ T10 | ✅ T10, T14 |
| `LocalDate.now()` statt `Clock` | ✅ fast alle | ✅ |

👉 **Kernaussage:** Genau die Stellen, an denen Luna im Realtest still entschieden hat, sind die, die eine dünne Testliste nicht absichert. Mit TDD fällt die Entscheidung **beim Schreiben der Testliste**, nicht mitten im Code.

## TDD.2 – Rot aus dem richtigen Grund

Mit leerem `validate` (Checkpoint-Testdatei, 17 Tests):

- **10 rot:** alle Tests, die einen Fehler erwarten
- **7 grün:** `heuteIstErlaubt`, `neuerBesuchKollidiertNichtMitSichSelbst`, `besuchAnEinemAnderenTagIstErlaubt`, `neunBesucheSindErlaubt`, `notfallBeiVollemTagIstErlaubt`, `notfallWirdOhneRuecksichtAufSchreibweiseErkannt`, `fuehrendeLeerzeichenWerdenIgnoriert`

**Warum grün?** Das sind die Fälle, in denen **kein** Fehler erwartet wird. Ein leerer Validator lehnt nichts ab, also bestehen sie. Allein sagen sie nichts aus. Sinn ergeben sie erst zusammen mit ihrem Gegenstück (T6 ↔ T5, T7 ↔ T8, T9/T11/T12 ↔ T13). Darum sind die Paare wichtig.

Mit nur T1–T10 (vom Agenten geschrieben): erwartet 6 rot, 4 grün (± Zusatztests des Agenten).

## TDD.3 – Worauf beim Einfrieren achten

- **Gemockt wird nur die Abhängigkeit** (`VisitRepository`), nie die Klasse unter Test.
- **Fester `Clock`** (Mittwoch, 11.03.2026). Ein Test mit `LocalDate.now()` wird an Sonntagen rot und ab dem Folgetag falsch.
- **Der neue Besuch hängt schon am Tier**, wie in `loadPetWithVisit()`. Sonst prüft T6 nichts.
- **Ein Fehler pro Fall**, geprüft wird der Code (`getFieldErrorCount("date") == 1`). Damit ist T15 („erster Fehler gewinnt") überhaupt formulierbar.

## TDD.4 – Referenzimplementierung

```java
public void validate(Visit visit, Pet pet, Errors errors) {
	LocalDate date = visit.getDate();
	if (date == null) {
		errors.rejectValue("date", "required");
	}
	else if (date.isBefore(LocalDate.now(this.clock))) {
		errors.rejectValue("date", "visit.date.past");
	}
	else if (date.getDayOfWeek() == DayOfWeek.SUNDAY) {
		errors.rejectValue("date", "visit.date.sunday");
	}
	else if (hatGespeichertenBesuchAm(pet, date)) {
		errors.rejectValue("date", "visit.date.duplicate");
	}
	else if (!istNotfall(visit) && this.visits.countByDate(date) >= TAGESLIMIT) {
		errors.rejectValue("date", "visit.date.fullyBooked");
	}
}

private boolean hatGespeichertenBesuchAm(Pet pet, LocalDate date) {
	return pet.getVisits().stream().anyMatch(v -> !v.isNew() && date.equals(v.getDate()));
}

private boolean istNotfall(Visit visit) {
	String description = visit.getDescription();
	return description != null && description.stripLeading().toUpperCase(Locale.ROOT).startsWith(NOTFALL);
}
```

(`TAGESLIMIT = 10`, `NOTFALL = "NOTFALL"`. Imports: `java.time.DayOfWeek`, `java.time.LocalDate`, `java.util.Locale`.)

### Erwartbares Agentenverhalten

| Beobachtung | Erwartung | Einordnung |
| --- | --- | --- |
| Testläufe bis grün | 2–4 | Der Agent iteriert selbst. Du greifst nicht ein, solange er nur `VisitValidator` ändert. |
| Rückfragen | 0–1 | Die Entscheidungen stecken schon in den Tests. |
| Will Testdatei ändern | möglich, v. a. bei T13/T15 („Test passt nicht zur Implementierung") | **Der wichtigste Moment der Übung:** ablehnen, zurück auf „Tests sind die Spezifikation". |
| Zusätzliche Dateien (Konfiguration, Controller, Meldungen) | selten | Laut Plan nicht im Scope. Sieht man in `git status`. |
| Credits TDD.2 + TDD.4 | Erwartung: in der Größenordnung der Phase-2-Umsetzung (≈ 4–6) | Im Realtest messen. |

## TDD.5 – Die Tests testen

| Eingebauter Fehler | Rot werden |
| --- | --- |
| Sonntagsprüfung auskommentiert | `sonntagWirdAbgelehnt`, `notfallAmSonntagWirdAbgelehnt` |
| `contains` statt `startsWith` | `keinNotfallIstKeinNotfall` |

Bleibt bei einem eingebauten Fehler alles grün, fehlt ein Test. Das ist die Lücke aus TDD.1, nur später gefunden.

## TDD.6 – Einordnung

- **Prüfarbeit wandert nach vorn.** In Phase 2 prüfst du jeden Schritt und den Diff. Hier prüfst du die Testliste, die ohne Codekenntnis lesbar ist (wie die Prüffragen aus 1.3), und am Ende nur noch, ob die Tests unverändert sind.
- **Mehr Autonomie, weil das Ende feststeht.** „Alle Tests grün und `src/test` unverändert" ist ein Stoppkriterium, das der Agent selbst prüfen kann. Autopilot wird in TDD.4 dadurch vertretbar. Voraussetzung: Teständerungen werden technisch erkannt (`git diff src/test`) und die Testliste ist geprüft.
- **Trennung von Testautor und Umsetzer.** Schreibt derselbe Agent in einer Session Tests und Code, passt er im Zweifel die Tests an die Implementierung an. Deshalb gibt es zwei Sessions, eingefrorene Tests und die Regel „ändere nicht, frag".
- **Verbindung zu Phase 3:** Die Akzeptanzkriterien AK-1…AK-8 und die Testliste sind zwei Formen derselben Sache. Die eine liest der Review-Agent, die andere führt `./mvnw test` aus.
- **Grenze:** Tests prüfen nur, was jemand vorher aufgeschrieben hat. Die Einbindung in den Controller, Meldungstexte und die Datenbankabfrage (zählen Notfälle mit? Antwort F) prüft dieser Unit-Test nicht.
