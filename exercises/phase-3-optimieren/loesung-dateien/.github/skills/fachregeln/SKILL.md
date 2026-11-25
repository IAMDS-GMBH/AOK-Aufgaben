---
name: fachregeln
description: Findet und liest die verbindlichen Fachregeln des Fachbereichs (Fachbereichsreglement, Geschäftsregeln, fachliche Vorgaben) zu einem Thema, z. B. Besuche, Termine, Buchungen, Visits, Tageslimit, Notfälle. Nutzen beim Planen, Umsetzen oder Prüfen jeder fachlichen Änderung, bevor eine fachliche Annahme getroffen wird.
---

# Fachregeln finden und anwenden

Die Regeln stehen nicht in diesem Skill, sondern in den Dokumenten des Fachbereichs unter `docs/fachregeln/`. Dieser Skill beschreibt, wo sie liegen und wie du sie nutzt.

## Vorgehen

1. Lies die Übersicht `docs/fachregeln/README.md`. Sie ordnet jedem Thema ein Dokument und Stichworte zu.
2. Wähle die Dokumente, deren Thema oder Stichworte zur Aufgabe passen (Komponente im Ticket, Begriffe im Ticket, betroffene Klassen). Lies im Zweifel ein Dokument mehr.
3. Lies jedes gewählte Dokument vollständig: **Regeln und Klärungen** gelten zusammen.
4. Übernimm die Regeln mit ihrer Nummer (z. B. FR-5) in Plan, Tests oder Review, damit nachvollziehbar bleibt, woher eine Anforderung kommt.
5. Kein passendes Dokument? Durchsuche `docs/fachregeln/` nach den Begriffen aus dem Ticket. Findest du dann nichts, sag das ausdrücklich und frag nach. Erfinde keine Regeln.
6. Widersprechen sich Ticket und Fachregel, entscheide nicht selbst: Rückfrage.

## Grenzen

- Nur lesen. Fachregel-Dokumente änderst du nur auf ausdrückliche Anweisung; sie werden vom Fachbereich gepflegt.
- Akzeptanzkriterien eines Tickets sind keine Fachregeln. Sie gelten nur für dieses Ticket.

## Optional: Confluence und Jira (MCP)

Nur wenn ein Atlassian-MCP-Server verbunden ist (Werkzeuge zum Suchen in Confluence bzw. Jira). Bereich und Labels sind Beispiele und müssen an euer Wiki angepasst werden.

- **Confluence:** Seiten im Bereich `FACH` mit Label `fachregel` und dem Thema als Label, z. B. CQL `space = FACH AND label = fachregel AND label = besuche`
- **Jira:** fachliche Entscheidungen zur Komponente, z. B. JQL `component = Besuche AND labels = fachentscheidung`

Gib bei Regeln aus Confluence oder Jira Titel und Link an. Weicht eine Quelle von `docs/fachregeln/` ab, nenne beide und frag nach.
