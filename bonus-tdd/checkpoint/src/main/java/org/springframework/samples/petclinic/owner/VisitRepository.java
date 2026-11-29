package org.springframework.samples.petclinic.owner;

import java.time.LocalDate;

import org.springframework.data.repository.Repository;

/**
 * Zählt Besuche pro Tag für das Tageslimit (PET-142).
 */
public interface VisitRepository extends Repository<Visit, Integer> {

	long countByDate(LocalDate date);

}
