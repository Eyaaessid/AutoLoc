package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.entity.Maintenance;

import java.time.LocalDate;
import java.util.List;

public interface IMaintenanceRepository extends JpaRepository<Maintenance, Long> {
	List<Maintenance> findByDateFinBetween(LocalDate debut, LocalDate fin);
}
