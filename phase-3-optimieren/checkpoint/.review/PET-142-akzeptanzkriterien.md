# PET-142 – Akzeptanzkriterien

*Vom Fachbereich abgenommen. Gilt für das **Anlegen neuer Besuche** (Formular „Besuch hinzufügen"). Jedes Kriterium muss durch einen Test oder nachvollziehbaren Code belegt sein.*

## Fachliche Kriterien

| Nr. | Kriterium | Beispiel |
| --- | --- | --- |
| AK-1 | Ein Besuch ohne Datum wird abgelehnt. | leeres Datumsfeld → Fehler am Feld `date` |
| AK-2 | Ein Besuch mit Datum vor heute wird abgelehnt. Ein Besuch für **heute** ist erlaubt. | gestern → Fehler · heute → gespeichert |
| AK-3 | Ein Besuch an einem Sonntag wird abgelehnt. | nächster Sonntag → Fehler |
| AK-4 | Hat dasselbe Tier am selben Tag schon einen gespeicherten Besuch, wird ein weiterer abgelehnt. Andere Tiere am selben Tag sind erlaubt. | Tier hat Besuch am 10.03. → zweiter Besuch am 10.03. abgelehnt |
| AK-5 | Pro Tag sind höchstens **10 Besuche für die gesamte Praxis** möglich (fester Wert). | 9 vorhanden → 10. erlaubt · 10 vorhanden → 11. abgelehnt |
| AK-6 | Ein **Notfall** darf auch gebucht werden, wenn der Tag voll ist. Notfall = Beschreibung beginnt mit „NOTFALL", Groß-/Kleinschreibung egal, führende Leerzeichen ignoriert. | „  Notfall: Biss" bei 10 vorhandenen → erlaubt · „Kein Notfall" → abgelehnt |
| AK-7 | Für Notfälle gelten alle anderen Regeln (AK-1 bis AK-4). Ein Notfall belegt einen der 10 Plätze. | Notfall am Sonntag → abgelehnt |
| AK-8 | Fehlermeldungen erscheinen am Datumsfeld, auf Deutsch und Englisch. | siehe Tabelle unten |

| Regel | Deutsch | Englisch |
| --- | --- | --- |
| Vergangenheit | Das Datum darf nicht in der Vergangenheit liegen. | The date must not be in the past. |
| Sonntag | Sonntags ist die Praxis geschlossen. | The clinic is closed on Sundays. |
| Doppelbuchung | Für dieses Tier gibt es an diesem Tag bereits einen Besuch. | This pet already has a visit on this day. |
| Tageslimit | An diesem Tag sind keine Termine mehr frei. | No appointments are available on this day. |

## Rahmenbedingungen

| Nr. | Kriterium |
| --- | --- |
| RB-1 | Die Prüfung erfolgt serverseitig beim Speichern. Das Formular bleibt unverändert (kein JavaScript, keine Datumsbeschränkung im Formular). |
| RB-2 | Alle bestehenden Tests laufen weiter (`./mvnw test`). Kein Test wurde gelöscht, deaktiviert oder abgeschwächt. |
| RB-3 | Die neuen Regeln sind durch Tests abgedeckt, die das Verhalten prüfen (nicht nur, dass ein Mock aufgerufen wird). |
| RB-4 | Nicht verlangt und nicht Teil der Änderung: Feiertage, Konfigurierbarkeit des Limits, Release-Notes, Dokumentation, Änderungen an Instructions. |
