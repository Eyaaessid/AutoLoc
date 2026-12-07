package tn.esprit.autoloc.service;

import tn.esprit.autoloc.entity.Vehicule;
import tn.esprit.autoloc.entity.CategorieVehicule;
import java.util.List;
import java.math.BigDecimal;
import java.util.Set;

public interface IVehiculeService {
        List<Vehicule> getVehiculesByAgence(Long idAgence);
    List<Vehicule> findByMarque(String marque);
    List<Vehicule> findByCategorie(CategorieVehicule categorie);
    List<Vehicule> findDisponibles();
    List<Vehicule> searchMarque(String contient);
    List<Vehicule> searchModele(String debut);
    List<Vehicule> findTarifSuperieur(BigDecimal valeur);
    List<Vehicule> findTarifInferieur(BigDecimal valeur);
    List<Vehicule> findTarifMinimum(BigDecimal valeur);
    List<Vehicule> findDisponiblesByMarque(String marque);
    List<Vehicule> findSuvAndBerline();
    List<Vehicule> findMarqueTarifInferieur(String marque, BigDecimal valeur);
    List<Vehicule> findDisponiblesOrderByTarif();
    List<Vehicule> findAllOrderByTarifDesc();
    Vehicule create(Vehicule entite);
    Vehicule findById(Long id);
    List<Vehicule> findAll();
    Vehicule update(Long id, Vehicule entite);
    void deleteById(Long id);
}
