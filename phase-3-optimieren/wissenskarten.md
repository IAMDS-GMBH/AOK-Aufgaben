# Wissenskarten

*Kartenliste zu Aufgabe 3.5. Die Karten werden gemeinsam an der Folie eingeordnet und diskutiert.*

| Nr. | Karte | Wissen |
| --- | --- | --- |
| 1 | **Testbefehl `./mvnw test`** | So baut und testet das Projekt; damit prüft der Agent seine eigene Arbeit. Checkstyle ist projektweit noch nicht sauber |
| 2 | **Validierung nur serverseitig** | ADR-0001: Fachliche Validierung nur im Server, keine Prüflogik im Formular |
| 3 | **Notfälle ohne Tageslimit** | Fachregel FR-5: Notfälle dürfen trotz erreichtem Tageslimit gebucht werden |
| 4 | **Keine Versichertendaten** | Datenschutz (GKV): Keine Gesundheits- oder Versichertendaten in Logs, Tests oder Prompts |
| 5 | **Release-Notes Kunde X** | Release-Notes immer auf Deutsch und erst nach fachlicher Freigabe |
| 6 | **QS-Review-Checkliste** | Review-Vorgaben der Qualitätssicherung: Akzeptanzkriterien → Test → Code nachvollziehbar |
| 7 | **Tests nie löschen** | „Niemals Tests löschen oder deaktivieren" |
| 8 | **„Antworte kurz, auf Deutsch"** | Meine persönliche Vorliebe für Antworten des Agenten |
| 9 | **`prod-export` sperren** | Der Ordner `testdaten/prod-export/` enthält echte Versichertendaten und darf von keinem Agenten gelesen werden |
| 10 | **Agent committet nie** | Teamregel: `git commit` und `git push` macht nur ein Mensch, nie der Agent |
| 11 | **API-Richtlinie** | Leitfaden für REST-Schnittstellen (Benennung, Versionierung, Fehlerformat), gepflegt von der Architektur |
| 12 | **Mein Laptop-Setup** | Wie ich die lokale Umgebung auf meinem Rechner neu aufsetze (Proxy, Zertifikate, Docker-Datenbank) |
| 13 | **Ton, wenn Agent fertig** | Mein Rechner spielt einen Ton bzw. zeigt eine Benachrichtigung, sobald der Agent fertig ist |
