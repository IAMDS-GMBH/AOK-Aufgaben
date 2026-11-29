# Phase 2 – Umsetzen mit dem günstigen Modell · Lösung

*Nachschlagewerk zu Phase 2 und Startpunkt für Phase 3.*

## Ergebnisse dieser Phase

| Ergebnis | Wo |
| --- | --- |
| Umgesetzter, **nicht committeter** Code zu PET-142 | Arbeitsverzeichnis des PetClinicRepositorys |
| Referenzplan | `docs/plans/PET-142-plan.md` im PetClinicRepository |
| Dein Eingriffs-Protokoll (was der Agent zusätzlich tat, deine Eingriffe, Rückfragen) | `aufgabe.md`, Aufgabe 2.3 |
| Deine Kostensumme Phase 1 + 2 | `aufgabe.md`, Aufgabe 2.5 |
| Deine Umsetzungs-Session mit dem Regel-Block | Chat-Verlauf (in Phase 3 für die Korrekturrunde weiterverwendet) |

## Kernaussagen

1. **Ein starker Plan macht das günstige Modell gut.** Mit dem Referenzplan setzt GPT-6 Luna PET-142 für wenige Credits um, in derselben Struktur wie Opus.
2. **Steuern und prüfen musst du trotzdem.** Auch mit gutem Plan tun Agenten Dinge, die niemand verlangt hat.
3. **Ein entschiedener Plan spart Zeit und Credits.** Offene Punkte gehören in die Planung, nicht in die Umsetzung.

## Lösungen zu den Aufgaben

### Aufgabe 2.2 – Arbeitsregeln

Jede Regel im Regel-Block hat einen Grund aus den Testläufen:

| Regel | Warum |
| --- | --- |
| Nur den genannten Schritt umsetzen und stoppen | Du kannst nach jedem Schritt prüfen und eingreifen |
| Nichts committen | Ohne Regel haben Opus und Haiku ungefragt committet, Haiku direkt auf `main` |
| Niemals Tests löschen oder deaktivieren | Haiku hat Tests gelöscht, um grün zu werden |
| Nachfragen statt annehmen | Kernaussage aus Phase 1 |

### Aufgabe 2.3 – Schritte umsetzen

Erwartetes Ergebnis je Schritt (entspricht dem Referenzplan):

| Schritt | Ergebnis |
| --- | --- |
| 1 | `VisitRepository` mit `countByDate` |
| 2 | `VisitValidator` mit `Clock`; Reihenfolge: erforderlich → Vergangenheit → Sonntag → Doppelbuchung (`!isNew()`) → Tageslimit außer Notfall |
| 3 | Aufruf im `VisitController` nach `@Valid`, `Clock`-Bean, vier Meldungen in `messages.properties` und `messages_de.properties` |
| 4 | `VisitValidatorTests` inkl. Notfall-Fälle, `VisitControllerTests` mit festem Werktag |

**Rückfragen:** Der Referenzplan beantwortet die meisten Fragen schon (Notfall-Erkennung, Zählstrategie). Rückfragen sind deshalb selten, am ehesten D (Meldungstexte) oder E (Formular). Wer mit dem eigenen Opus-Plan arbeitet, bekommt deutlich mehr Rückfragen (F–H). Keine Rückfrage ist auch ein gutes Ergebnis.

### Aufgabe 2.4 – Ergebnis prüfen

- `./mvnw test` grün, inkl. `I18nPropertiesSyncTest`
- `git status`: neue Dateien `VisitRepository`, `VisitValidator`, `VisitValidatorTests`, eine kleine `Clock`-Konfiguration; geändert: `VisitController`, `messages*.properties`, `VisitControllerTests`
- **Keine** Release-Notes, **kein** Commit, keine Änderung an Formular oder `.github/`
- Alle vier Fachregeln aus Phase 1 umgesetzt, **auch die Notfall-Regel**

### Aufgabe 2.5 – Kosten

| | Credits (Testwerte) |
| --- | --- |
| Phase 1, Plan mit Opus inkl. Schärfen | ca. 60–75 |
| Phase 2, Umsetzung mit Luna, Schritt für Schritt | ca. 4–8 |
| **Summe** | **ca. 65–85** |
| Zum Vergleich: Opus plant und setzt um | ca. 200 |
| Zum Vergleich: Haiku ohne Plan | ca. 60, schlechteres Ergebnis |

**Reflexion:**

- *Wo musstest du eingreifen, obwohl der Plan gut war?* Typisch: Extras wie Release-Notes, mehrere Schritte auf einmal, fehlende Notfall-Regel im Code.
- *Was tut der Agent in einer neuen Session ohne deinen Regel-Block?* Die Regeln sind weg. Ohne sie haben Agenten im Test ungefragt committet, Release-Notes ergänzt und Tests gelöscht.
- *Deine Summe im Vergleich?* Opus plant, Luna setzt um: etwa ein Drittel bis die Hälfte der Kosten von „Opus macht alles", bei gleichem oder besserem Ergebnis.

## Typische Stolperstellen

| Stolperstelle | Ursache | Was tun |
| --- | --- | --- |
| Release-Notes oder Notiz in `copilot-instructions.md` ergänzt | Agent macht mehr als verlangt | „Stand das im Plan?" → zurücksetzen lassen |
| Ungefragter Commit | Regel nicht gegeben oder übergangen | Regel aus 2.2 erneut nennen |
| Tests gelöscht oder abgeschwächt, damit alles grün ist | Agent will Erfolg melden | Sofort stoppen und zurücksetzen |
| Doppelbuchung lehnt jeden Besuch ab | `isNew()`-Selbstkollision | Steht im Plan: ungespeicherte Besuche überspringen |
| Test schlägt sonntags fehl | `Visit()` setzt heute als Datum | Fester `Clock` in Tests (steht im Plan) |
| Bean-Namenskonflikt beim Test-`Clock` | zwei `Clock`-Beans | Agent findet es beim Testlauf. Deshalb laufen Tests in jedem Schritt. |
| Notfall-Regel fehlt im Code | Regel 6 im Referenzplan übersehen | Abgleich mit den Fachregeln in 2.4 |
| `messages_en.properties` wird befüllt | Datei ist bewusst leer | Unnötig, aber kein Fehler |
| Nach dem Zurücksetzen bleiben **leere** Dateien zurück | Zurücksetzen leert neue Dateien, statt sie zu löschen | `git status` prüfen, Reste löschen. Sonst füllt der nächste Agent die „Platzhalter". |
| Agent sieht Planungsverlauf oder fremde Änderungen | Modellwechsel in derselben Session, offene Editor-Tabs | Neue Session, nur den Plan anhängen, Tabs schließen |

## Startpunkt für Phase 3

- **Nichts committen.** Der Review-Agent in Phase 3 prüft genau diese uncommitteten Änderungen (`#changes`).
- **Umsetzungs-Session behalten.** In Aufgabe 3.3 gibst du dort die Befunde des Review-Agenten zur Korrektur zurück (in der Bonusaufgabe Retro exportierst du sie nach `.chats/phase-2.json`).
- **Nicht fertig geworden?** Kein Problem. Das Review in Phase 3 funktioniert auch mit einem Zwischenstand und zeigt, welche Kriterien noch fehlen.
- **Die offenen Fragen für Phase 3:** Erfüllt dein Ergebnis wirklich alle Anforderungen? Das prüft ein zweiter Agent mit frischem Kontext. Und deine Antworten auf Rückfragen gelten nur in dieser Session: Was davon für alle Besuche gilt, machst du in Phase 3 zu einem Skill.
