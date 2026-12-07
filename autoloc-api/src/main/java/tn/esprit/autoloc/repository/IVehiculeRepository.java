package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.entity.CategorieVehicule;
import tn.esprit.autoloc.entity.StatutVehicule;
import tn.esprit.autoloc.entity.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {
	@Query("SELECT v FROM Vehicule v WHERE v.agence.idAgence = :idAgence")
	List<Vehicule> getVehiculesByAgence(@Param("idAgence") Long idAgence);

	List<Vehicule> findByMarque(String marque);
	List<Vehicule> findByCategorie(CategorieVehicule categorie);
	List<Vehicule> findByStatut(StatutVehicule statut);
	List<Vehicule> findByMarqueContainingIgnoreCase(String marque);
	List<Vehicule> findByModeleStartingWithIgnoreCase(String modele);
	List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);
	List<Vehicule> findByTarifJournalierLessThan(BigDecimal tarif);
	List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal tarif);
	List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);
	List<Vehicule> findByCategorieIn(List<CategorieVehicule> categories);
	List<Vehicule> findByMarqueAndTarifJournalierLessThan(String marque, BigDecimal tarif);
	List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);
	List<Vehicule> findAllByOrderByTarifJournalierDesc();
}
