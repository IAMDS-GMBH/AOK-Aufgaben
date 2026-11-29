# Copilot-Instructions für das PetClinicRepository

## Arbeitsweise

- Setze nur den Planschritt oder die Aufgabe um, die genannt wird, und stoppe danach.
- Committe nie selbst. Der Mensch committet.
- Lösche, deaktiviere oder schwäche niemals Tests ab. Schlägt ein Test fehl, stoppe und frag nach.
- Lässt der Auftrag eine fachliche Entscheidung offen, frag nach, statt anzunehmen.
- Ergänze Release-Notes, Dokumentation oder Konfigurationsoptionen nur auf ausdrückliche Anweisung.

## Projektwissen

- Build und Tests: `./mvnw test`
- Architekturentscheidungen stehen in `docs/adr/`. Lies sie, bevor du einen Plan erstellst, und halte dich daran.
- Fachregeln des Fachbereichs stehen in `docs/fachregeln/`. Nutze den Skill `fachregeln`, um die passenden Dokumente zu finden, bevor du fachliche Annahmen triffst.
