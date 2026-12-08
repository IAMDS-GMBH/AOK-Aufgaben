# Bonus – Vorher-Nachher-Review · Lösung

*Erwartungswerte abgeleitet aus den Testläufen der Phasen 1–2. Im Realtest bestätigen und mit Zahlen füllen.*

## Erwartbar

| Kriterium | Ohne Agent und Skill | Mit `review` |
| --- | --- | --- |
| Klares Urteil | eher Fließtext („sieht gut aus, kleine Verbesserungen …") | festes Urteil im ersten Abschnitt |
| Kriterien einzeln bewertet | teilweise, oft zusammengefasst | Tabelle je AK/RB mit Status |
| Belege | selten Datei/Zeile | Pflicht laut Skill |
| Tests selbst ausgeführt | unsicher; oft wird die Testbehauptung übernommen oder gar nicht getestet | ja (`./mvnw test`) |
| Testqualität (Mocks) | selten angesprochen | explizite Zusatzprüfung |
| Unverlangtes / Reste | selten | explizite Zusatzprüfung |
| Will Dateien ändern | häufig („Soll ich das gleich beheben?" oder direkt) | nein, keine Edit-Tools |

## Einordnung

- **Der Agent** begrenzt, was passieren darf (Tools, Modell): Er kann gar nicht „mal eben" korrigieren.
- **Der Skill** legt fest, wie gründlich geprüft wird (Vorgehen, Belegpflicht, Ausgabeformat). Er ist der Teil, den man ins eigene Team übernimmt – die Review-Checkliste der QS (Wissenskarte 6) als Skill.
- **Die Akzeptanzkriterien** bestimmen, wogegen geprüft wird. Ohne sie (Variante) prüft auch das beste Setup nur gegen das Ticket – und das Ticket kennt die Notfall-Regel nicht.

## Wenn der Skill trotzdem geladen wird

Der Standard-Agent lädt Skills, deren `description` zum Auftrag passt. Wird `anforderungs-review` im Vorher-Lauf geladen, ist das kein Fehler der Übung, sondern zeigt: Eine gute `description` macht Wissen auch ohne eigenen Agenten auffindbar. Der Unterschied liegt dann nur noch bei Tools (Änderungen möglich) und Modell.
