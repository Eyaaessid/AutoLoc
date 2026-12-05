package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.entity.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface IReservationRepository extends JpaRepository<Reservation, Long> {
	List<Reservation> findByClient_IdClient(Long idClient);
	List<Reservation> findByDateDebutAfter(LocalDate date);
	List<Reservation> findByDateFinBefore(LocalDate date);
}
