package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.entity.CategorieVehicule;
import tn.esprit.autoloc.entity.StatutVehicule;
import tn.esprit.autoloc.entity.Vehicule;
import tn.esprit.autoloc.service.IVehiculeService;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/vehicules")
@RequiredArgsConstructor
@Tag(name = "Véhicules", description = "Gestion des véhicules")
public class VehiculeController {
    private final IVehiculeService vehiculeService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer un véhicule")
    @ApiResponses({@ApiResponse(responseCode = "201", description = "Véhicule créé"),
            @ApiResponse(responseCode = "400", description = "Requête invalide")})
    public Vehicule create(@RequestBody Vehicule vehicule) {
        return vehiculeService.create(vehicule);
    }

    @GetMapping
    @Operation(summary = "Lister les véhicules")
    @ApiResponse(responseCode = "200", description = "Liste des véhicules")
    public List<Vehicule> findAll() {
        return vehiculeService.findAll();
    }

    @GetMapping("/marque/{marque}")
    @Operation(summary = "Rechercher les véhicules par marque")
    @ApiResponse(responseCode = "200", description = "Véhicules de cette marque")
    public List<Vehicule> findByMarque(@Parameter(description = "Marque recherchée") @PathVariable String marque) {
        return vehiculeService.findByMarque(marque);
    }

    @GetMapping("/agence/{idAgence}")
    @Operation(summary = "Lister les véhicules d'une agence via JPQL")
    @ApiResponse(responseCode = "200", description = "Véhicules de l'agence")
    public List<Vehicule> getVehiculesByAgence(
            @Parameter(description = "Identifiant de l'agence") @PathVariable Long idAgence) {
        return vehiculeService.getVehiculesByAgence(idAgence);
    }

    @GetMapping("/categorie/{categorie}")
    @Operation(summary = "Rechercher les véhicules par catégorie")
    @ApiResponse(responseCode = "200", description = "Véhicules de cette catégorie")
    public List<Vehicule> findByCategorie(
            @Parameter(description = "Catégorie du véhicule") @PathVariable CategorieVehicule categorie) {
        return vehiculeService.findByCategorie(categorie);
    }

    @GetMapping("/disponibles")
    @Operation(summary = "Lister les véhicules disponibles")
    @ApiResponse(responseCode = "200", description = "Véhicules disponibles")
    public List<Vehicule> findDisponibles() {
        return vehiculeService.findDisponibles();
    }

    @GetMapping("/search/marque")
    @Operation(summary = "Rechercher une marque contenant un texte")
    @ApiResponse(responseCode = "200", description = "Véhicules correspondants")
    public List<Vehicule> searchMarque(
            @Parameter(description = "Texte contenu dans la marque") @RequestParam("contient") String contient) {
        return vehiculeService.searchMarque(contient);
    }

    @GetMapping("/search/modele")
    @Operation(summary = "Rechercher un modèle commençant par un texte")
    @ApiResponse(responseCode = "200", description = "Véhicules correspondants")
    public List<Vehicule> searchModele(
            @Parameter(description = "Préfixe du modèle") @RequestParam("debut") String debut) {
        return vehiculeService.searchModele(debut);
    }

    @GetMapping("/tarif/superieur/{valeur}")
    @Operation(summary = "Rechercher les véhicules au-dessus d'un tarif")
    @ApiResponse(responseCode = "200", description = "Véhicules au-dessus du tarif")
    public List<Vehicule> findTarifSuperieur(
            @Parameter(description = "Tarif journalier minimal exclusif") @PathVariable BigDecimal valeur) {
        return vehiculeService.findTarifSuperieur(valeur);
    }

    @GetMapping("/tarif/inferieur/{valeur}")
    @Operation(summary = "Rechercher les véhicules sous un tarif")
    @ApiResponse(responseCode = "200", description = "Véhicules sous le tarif")
    public List<Vehicule> findTarifInferieur(
            @Parameter(description = "Tarif journalier maximal exclusif") @PathVariable BigDecimal valeur) {
        return vehiculeService.findTarifInferieur(valeur);
    }

    @GetMapping("/tarif/minimum/{valeur}")
    @Operation(summary = "Rechercher les véhicules à partir d'un tarif")
    @ApiResponse(responseCode = "200", description = "Véhicules au tarif minimal")
    public List<Vehicule> findTarifMinimum(
            @Parameter(description = "Tarif journalier minimal inclusif") @PathVariable BigDecimal valeur) {
        return vehiculeService.findTarifMinimum(valeur);
    }

    @GetMapping("/marque/{marque}/disponibles")
    @Operation(summary = "Rechercher les véhicules disponibles par marque")
    @ApiResponse(responseCode = "200", description = "Véhicules disponibles de cette marque")
    public List<Vehicule> findDisponiblesByMarque(
            @Parameter(description = "Marque recherchée") @PathVariable String marque) {
        return vehiculeService.findDisponiblesByMarque(marque);
    }

    @GetMapping("/categories/suv-berline")
    @Operation(summary = "Lister les SUV et les berlines")
    @ApiResponse(responseCode = "200", description = "SUV et berlines")
    public List<Vehicule> findSuvAndBerline() {
        return vehiculeService.findSuvAndBerline();
    }

    @GetMapping("/marque/{marque}/tarif-inferieur/{valeur}")
    @Operation(summary = "Rechercher une marque sous un tarif")
    @ApiResponse(responseCode = "200", description = "Véhicules correspondants")
    public List<Vehicule> findMarqueTarifInferieur(
            @Parameter(description = "Marque recherchée") @PathVariable String marque,
            @Parameter(description = "Tarif journalier maximal exclusif") @PathVariable BigDecimal valeur) {
        return vehiculeService.findMarqueTarifInferieur(marque, valeur);
    }

    @GetMapping("/disponibles/tri-tarif-croissant")
    @Operation(summary = "Trier les véhicules disponibles par tarif croissant")
    @ApiResponse(responseCode = "200", description = "Véhicules disponibles triés")
    public List<Vehicule> findDisponiblesOrderByTarif() {
        return vehiculeService.findDisponiblesOrderByTarif();
    }

    @GetMapping("/tri-tarif-decroissant")
    @Operation(summary = "Trier tous les véhicules par tarif décroissant")
    @ApiResponse(responseCode = "200", description = "Véhicules triés")
    public List<Vehicule> findAllOrderByTarifDesc() {
        return vehiculeService.findAllOrderByTarifDesc();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtenir un véhicule par son identifiant")
    @ApiResponses({@ApiResponse(responseCode = "200", description = "Véhicule trouvé"),
            @ApiResponse(responseCode = "404", description = "Véhicule introuvable")})
    public Vehicule findById(@Parameter(description = "Identifiant du véhicule") @PathVariable Long id) {
        return vehiculeService.findById(id);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier un véhicule")
    @ApiResponses({@ApiResponse(responseCode = "200", description = "Véhicule modifié"),
            @ApiResponse(responseCode = "400", description = "Requête invalide"),
            @ApiResponse(responseCode = "404", description = "Véhicule introuvable")})
    public Vehicule update(@Parameter(description = "Identifiant du véhicule") @PathVariable Long id,
                           @RequestBody Vehicule vehicule) {
        return vehiculeService.update(id, vehicule);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Supprimer un véhicule")
    @ApiResponses({@ApiResponse(responseCode = "204", description = "Véhicule supprimé"),
            @ApiResponse(responseCode = "404", description = "Véhicule introuvable")})
    public void deleteById(@Parameter(description = "Identifiant du véhicule") @PathVariable Long id) {
        vehiculeService.deleteById(id);
    }
}
