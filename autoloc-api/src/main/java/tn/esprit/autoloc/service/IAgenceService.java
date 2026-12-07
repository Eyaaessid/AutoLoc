package tn.esprit.autoloc.service;

import tn.esprit.autoloc.entity.Agence;
import java.util.List;
import java.util.Map;
import java.util.Set;

public interface IAgenceService {
    List<Map<String, Object>> countVehiculesByAgence();
    List<Agence> findByVille(String ville);
    List<Agence> searchNomEndingWith(String fin);
    Agence create(Agence entite);
    Agence findById(Long id);
    List<Agence> findAll();
    Agence update(Long id, Agence entite);
    void deleteById(Long id);
}
