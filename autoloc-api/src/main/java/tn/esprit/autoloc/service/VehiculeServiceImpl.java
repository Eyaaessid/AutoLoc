package tn.esprit.autoloc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.entity.Vehicule;
import tn.esprit.autoloc.entity.CategorieVehicule;
import tn.esprit.autoloc.entity.StatutVehicule;
import tn.esprit.autoloc.repository.IVehiculeRepository;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VehiculeServiceImpl implements IVehiculeService {
    private final IVehiculeRepository vehiculeRepository;

    @Override
    public List<Vehicule> getVehiculesByAgence(Long idAgence) {
        return vehiculeRepository.getVehiculesByAgence(idAgence);
    }

    @Override
    public List<Vehicule> findByMarque(String marque) {
        return vehiculeRepository.findByMarque(marque);
    }

    @Override
    public List<Vehicule> findByCategorie(CategorieVehicule categorie) {
        return vehiculeRepository.findByCategorie(categorie);
    }

    @Override
    public List<Vehicule> findDisponibles() {
        return vehiculeRepository.findByStatut(StatutVehicule.DISPONIBLE);
    }

    @Override
    public List<Vehicule> searchMarque(String contient) {
        return vehiculeRepository.findByMarqueContainingIgnoreCase(contient);
    }

    @Override
    public List<Vehicule> searchModele(String debut) {
        return vehiculeRepository.findByModeleStartingWithIgnoreCase(debut);
    }

    @Override
    public List<Vehicule> findTarifSuperieur(BigDecimal valeur) {
        return vehiculeRepository.findByTarifJournalierGreaterThan(valeur);
    }

    @Override
    public List<Vehicule> findTarifInferieur(BigDecimal valeur) {
        return vehiculeRepository.findByTarifJournalierLessThan(valeur);
    }

    @Override
    public List<Vehicule> findTarifMinimum(BigDecimal valeur) {
        return vehiculeRepository.findByTarifJournalierGreaterThanEqual(valeur);
    }

    @Override
    public List<Vehicule> findDisponiblesByMarque(String marque) {
        return vehiculeRepository.findByMarqueAndStatut(marque, StatutVehicule.DISPONIBLE);
    }

    @Override
    public List<Vehicule> findSuvAndBerline() {
        return vehiculeRepository.findByCategorieIn(List.of(CategorieVehicule.SUV, CategorieVehicule.BERLINE));
    }

    @Override
    public List<Vehicule> findMarqueTarifInferieur(String marque, BigDecimal valeur) {
        return vehiculeRepository.findByMarqueAndTarifJournalierLessThan(marque, valeur);
    }

    @Override
    public List<Vehicule> findDisponiblesOrderByTarif() {
        return vehiculeRepository.findByStatutOrderByTarifJournalierAsc(StatutVehicule.DISPONIBLE);
    }

    @Override
    public List<Vehicule> findAllOrderByTarifDesc() {
        return vehiculeRepository.findAllByOrderByTarifJournalierDesc();
    }

    @Override
    public Vehicule create(Vehicule entite) {
        if (entite.getIdVehicule() != null) {
            throw new IllegalArgumentException("L'ID doit être null pour une création");
        }
        if (entite.getTarifJournalier() != null && entite.getTarifJournalier().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Le tarif journalier ne peut pas être négatif");
        }
        return vehiculeRepository.save(entite);
    }

    @Override
    public Vehicule findById(Long id) {
        return vehiculeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule", id));
    }

    @Override
    public List<Vehicule> findAll() {
        return vehiculeRepository.findAll();
    }

    @Override
    public Vehicule update(Long id, Vehicule entite) {
        Vehicule existant = findById(id);
        if (entite.getTarifJournalier() != null && entite.getTarifJournalier().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Le tarif journalier ne peut pas être négatif");
        }
        existant.setImmatriculation(entite.getImmatriculation());
        existant.setMarque(entite.getMarque());
        existant.setModele(entite.getModele());
        existant.setCategorie(entite.getCategorie());
        existant.setTarifJournalier(entite.getTarifJournalier());
        existant.setStatut(entite.getStatut());
        existant.setAgence(entite.getAgence());
        existant.setEquipements(entite.getEquipements());
        return vehiculeRepository.save(existant);
    }

    @Override
    public void deleteById(Long id) {
        if (!vehiculeRepository.existsById(id)) {
            throw new ResourceNotFoundException("Vehicule", id);
        }
        vehiculeRepository.deleteById(id);
    }
}
