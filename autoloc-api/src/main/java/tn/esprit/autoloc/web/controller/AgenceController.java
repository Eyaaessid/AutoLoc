package tn.esprit.autoloc.web.controller;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.entity.Agence;
import tn.esprit.autoloc.service.IAgenceService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/agences")
@RequiredArgsConstructor
@Tag(name = "Agences", description = "Gestion des agences de location")
public class AgenceController {
    private final IAgenceService agenceService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer une agence")
    @ApiResponses({@ApiResponse(responseCode = "201", description = "Agence créée"),
            @ApiResponse(responseCode = "400", description = "Requête invalide")})
    public Agence create(@RequestBody Agence agence) {
        return agenceService.create(agence);
    }

    @GetMapping
    @Operation(summary = "Lister les agences")
    @ApiResponse(responseCode = "200", description = "Liste des agences")
    public List<Agence> findAll() {
        return agenceService.findAll();
    }

    @GetMapping("/vehicules/count")
    @Operation(summary = "Compter les véhicules par agence via JPQL")
    @ApiResponse(responseCode = "200", description = "Nombre de véhicules par agence")
    public List<Map<String, Object>> countVehiculesByAgence() {
        return agenceService.countVehiculesByAgence();
    }

    @GetMapping("/ville/{ville}")
    @Operation(summary = "Rechercher les agences par ville")
    @ApiResponse(responseCode = "200", description = "Agences de cette ville")
    public List<Agence> findByVille(@Parameter(description = "Ville recherchée") @PathVariable String ville) {
        return agenceService.findByVille(ville);
    }

    @GetMapping("/search/nom")
    @Operation(summary = "Rechercher un nom d'agence se terminant par un texte")
    @ApiResponse(responseCode = "200", description = "Agences correspondantes")
    public List<Agence> searchNomEndingWith(
            @Parameter(description = "Suffixe du nom") @RequestParam("fin") String fin) {
        return agenceService.searchNomEndingWith(fin);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtenir une agence par son identifiant")
    @ApiResponses({@ApiResponse(responseCode = "200", description = "Agence trouvée"),
            @ApiResponse(responseCode = "404", description = "Agence introuvable")})
    public Agence findById(@Parameter(description = "Identifiant de l'agence") @PathVariable Long id) {
        return agenceService.findById(id);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier une agence")
    @ApiResponses({@ApiResponse(responseCode = "200", description = "Agence modifiée"),
            @ApiResponse(responseCode = "400", description = "Requête invalide"),
            @ApiResponse(responseCode = "404", description = "Agence introuvable")})
    public Agence update(@Parameter(description = "Identifiant de l'agence") @PathVariable Long id,
                         @RequestBody Agence agence) {
        return agenceService.update(id, agence);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Supprimer une agence")
    @ApiResponses({@ApiResponse(responseCode = "204", description = "Agence supprimée"),
            @ApiResponse(responseCode = "404", description = "Agence introuvable")})
    public void deleteById(@Parameter(description = "Identifiant de l'agence") @PathVariable Long id) {
        agenceService.deleteById(id);
    }
}
