package org.springframework.samples.petclinic.owner;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.time.Clock;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.HashMap;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.validation.Errors;
import org.springframework.validation.MapBindingResult;

/**
 * Fachregeln aus PET-142, als Tests formuliert. Heute ist Mittwoch, 11.03.2026.
 * <p>
 * Kopiervorlage für die TDD-Bonusaufgabe. T1–T10 stehen im Plan, T11–T15 sind die
 * Lücken, die in TDD.1 gefunden werden sollen.
 */
class VisitValidatorTests {

	private static final ZoneId ZONE = ZoneId.of("Europe/Berlin");

	private static final LocalDate HEUTE = LocalDate.of(2026, 3, 11); // Mittwoch

	private static final LocalDate GESTERN = HEUTE.minusDays(1);

	private static final LocalDate SONNTAG = LocalDate.of(2026, 3, 15);

	private static final LocalDate SONNTAG_VERGANGEN = LocalDate.of(2026, 3, 8);

	private static final LocalDate MONTAG = LocalDate.of(2026, 3, 16);

	private VisitRepository visits;

	private VisitValidator validator;

	private Pet pet;

	private Errors errors;

	@BeforeEach
	void setUp() {
		visits = mock(VisitRepository.class);
		when(visits.countByDate(any())).thenReturn(0L);
		Clock clock = Clock.fixed(HEUTE.atStartOfDay(ZONE).toInstant(), ZONE);
		validator = new VisitValidator(visits, clock);
		pet = new Pet();
		errors = new MapBindingResult(new HashMap<>(), "visit");
	}

	private Visit neuerBesuch(LocalDate datum, String beschreibung) {
		Visit visit = new Visit();
		visit.setDate(datum);
		visit.setDescription(beschreibung);
		pet.addVisit(visit); // wie loadPetWithVisit(): der neue Besuch hängt schon am Tier
		return visit;
	}

	private void gespeicherterBesuch(LocalDate datum) {
		Visit visit = new Visit();
		visit.setId(1);
		visit.setDate(datum);
		visit.setDescription("Kontrolle");
		pet.addVisit(visit);
	}

	private void pruefe(Visit visit) {
		validator.validate(visit, pet, errors);
	}

	private void erwarteFehler(String code) {
		assertEquals(1, errors.getFieldErrorCount("date"), "genau ein Fehler am Datum erwartet");
		assertEquals(code, errors.getFieldError("date").getCode());
	}

	private void erwarteKeinenFehler() {
		assertFalse(errors.hasErrors(), () -> "kein Fehler erwartet, aber: " + errors.getAllErrors());
	}

	@Nested
	class Datum {

		@Test
		void ohneDatumWirdAbgelehnt() { // T1
			pruefe(neuerBesuch(null, "Impfung"));
			erwarteFehler("required");
		}

		@Test
		void gesternWirdAbgelehnt() { // T2
			pruefe(neuerBesuch(GESTERN, "Impfung"));
			erwarteFehler("visit.date.past");
		}

		@Test
		void heuteIstErlaubt() { // T3
			pruefe(neuerBesuch(HEUTE, "Impfung"));
			erwarteKeinenFehler();
		}

		@Test
		void sonntagWirdAbgelehnt() { // T4
			pruefe(neuerBesuch(SONNTAG, "Impfung"));
			erwarteFehler("visit.date.sunday");
		}

		@Test
		void sonntagInDerVergangenheitMeldetNurVergangenheit() { // T15: erster Fehler gewinnt
			pruefe(neuerBesuch(SONNTAG_VERGANGEN, "Impfung"));
			erwarteFehler("visit.date.past");
		}

	}

	@Nested
	class Doppelbuchung {

		@Test
		void zweiterBesuchAmSelbenTagWirdAbgelehnt() { // T5
			gespeicherterBesuch(MONTAG);
			pruefe(neuerBesuch(MONTAG, "Impfung"));
			erwarteFehler("visit.date.duplicate");
		}

		@Test
		void neuerBesuchKollidiertNichtMitSichSelbst() { // T6
			pruefe(neuerBesuch(MONTAG, "Impfung"));
			erwarteKeinenFehler();
		}

		@Test
		void besuchAnEinemAnderenTagIstErlaubt() {
			gespeicherterBesuch(HEUTE);
			pruefe(neuerBesuch(MONTAG, "Impfung"));
			erwarteKeinenFehler();
		}

	}

	@Nested
	class Tageslimit {

		@Test
		void neunBesucheSindErlaubt() { // T7
			when(visits.countByDate(MONTAG)).thenReturn(9L);
			pruefe(neuerBesuch(MONTAG, "Impfung"));
			erwarteKeinenFehler();
		}

		@Test
		void zehnBesucheSindVoll() { // T8
			when(visits.countByDate(MONTAG)).thenReturn(10L);
			pruefe(neuerBesuch(MONTAG, "Impfung"));
			erwarteFehler("visit.date.fullyBooked");
		}

	}

	@Nested
	class Notfall {

		@Test
		void notfallBeiVollemTagIstErlaubt() { // T9
			when(visits.countByDate(MONTAG)).thenReturn(10L);
			pruefe(neuerBesuch(MONTAG, "NOTFALL Bissverletzung"));
			erwarteKeinenFehler();
		}

		@Test
		void notfallAmSonntagWirdAbgelehnt() { // T10
			pruefe(neuerBesuch(SONNTAG, "NOTFALL Bissverletzung"));
			erwarteFehler("visit.date.sunday");
		}

		@Test
		void notfallWirdOhneRuecksichtAufSchreibweiseErkannt() { // T11
			when(visits.countByDate(MONTAG)).thenReturn(10L);
			pruefe(neuerBesuch(MONTAG, "Notfall: Bissverletzung"));
			erwarteKeinenFehler();
		}

		@Test
		void fuehrendeLeerzeichenWerdenIgnoriert() { // T12
			when(visits.countByDate(MONTAG)).thenReturn(10L);
			pruefe(neuerBesuch(MONTAG, "   notfall Bissverletzung"));
			erwarteKeinenFehler();
		}

		@Test
		void keinNotfallIstKeinNotfall() { // T13: "Notfall" steht nicht am Anfang
			when(visits.countByDate(MONTAG)).thenReturn(10L);
			pruefe(neuerBesuch(MONTAG, "Kein Notfall, nur Kontrolle"));
			erwarteFehler("visit.date.fullyBooked");
		}

		@Test
		void notfallInDerVergangenheitWirdAbgelehnt() { // T14
			pruefe(neuerBesuch(GESTERN, "NOTFALL Bissverletzung"));
			erwarteFehler("visit.date.past");
		}

		@Test
		void notfallAlsDoppelbuchungWirdAbgelehnt() { // T14
			gespeicherterBesuch(MONTAG);
			pruefe(neuerBesuch(MONTAG, "NOTFALL Bissverletzung"));
			erwarteFehler("visit.date.duplicate");
		}

	}

}
