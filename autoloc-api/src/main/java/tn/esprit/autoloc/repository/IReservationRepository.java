package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.entity.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface IReservationRepository extends JpaRepository<Reservation, Long> {
	@Query("SELECT r FROM Reservation r WHERE r.client.idClient = :idClient")
	List<Reservation> getReservationsByClient(@Param("idClient") Long idClient);

	List<Reservation> findByClient_IdClient(Long idClient);
	List<Reservation> findByDateDebutAfter(LocalDate date);
	List<Reservation> findByDateFinBefore(LocalDate date);
}
