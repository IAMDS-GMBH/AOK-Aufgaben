package org.springframework.samples.petclinic.owner;

import java.time.Clock;

import org.springframework.validation.Errors;

/**
 * Prüft neue Besuche gegen die Fachregeln aus PET-142.
 * <p>
 * Gerüst für die TDD-Bonusaufgabe: Die Methode ist absichtlich leer, damit die Tests
 * kompilieren und aus dem richtigen Grund rot sind.
 */
public class VisitValidator {

	private final VisitRepository visits;

	private final Clock clock;

	public VisitValidator(VisitRepository visits, Clock clock) {
		this.visits = visits;
		this.clock = clock;
	}

	public void validate(Visit visit, Pet pet, Errors errors) {
		// absichtlich leer – wird in Schritt 3 umgesetzt
	}

}
