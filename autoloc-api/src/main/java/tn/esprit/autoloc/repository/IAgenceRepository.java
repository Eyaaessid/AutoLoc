package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.entity.Agence;

import java.util.List;

public interface IAgenceRepository extends JpaRepository<Agence, Long> {
	List<Agence> findByVille(String ville);
	List<Agence> findByNomEndingWithIgnoreCase(String suffix);
}
