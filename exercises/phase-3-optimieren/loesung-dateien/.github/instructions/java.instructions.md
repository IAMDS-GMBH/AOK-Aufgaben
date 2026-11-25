---
applyTo: '**/*.java'
---

# Java-Konventionen

- Neue Klassen folgen dem Stil der umgebenden Klassen (Tabs, Lizenz-Header, Javadoc nur bei öffentlichen Methoden mit nicht offensichtlichem Verhalten).
- Testmethoden beschreiben das erwartete Verhalten im Namen (z. B. `rejectsVisitOnSunday`).
- Zeitabhängiger Code nutzt `Clock` (siehe `docs/adr/0002`).
