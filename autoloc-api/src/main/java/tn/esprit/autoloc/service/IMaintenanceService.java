package tn.esprit.autoloc.service;

import tn.esprit.autoloc.entity.Maintenance;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;

public interface IMaintenanceService {
    List<Maintenance> findByDateFinBetween(LocalDate debut, LocalDate fin);
    Maintenance create(Maintenance entite);
    Maintenance findById(Long id);
    List<Maintenance> findAll();
    Maintenance update(Long id, Maintenance entite);
    void deleteById(Long id);
}
