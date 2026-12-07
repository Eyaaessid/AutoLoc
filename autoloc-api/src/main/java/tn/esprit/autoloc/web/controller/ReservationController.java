package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.entity.Reservation;
import tn.esprit.autoloc.service.IReservationService;
import tn.esprit.autoloc.web.dto.ReservationResponseDto;

import java.util.List;
import java.time.LocalDate;

@RestController
@RequestMapping("/reservations")
@RequiredArgsConstructor
@Tag(name = "Réservations", description = "Gestion des réservations")
public class ReservationController {
    private final IReservationService reservationService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer une réservation")
    @ApiResponses({@ApiResponse(responseCode = "201", description = "Réservation créée"),
            @ApiResponse(responseCode = "400", description = "Requête invalide")})
    public Reservation create(@RequestBody Reservation reservation) {
        return reservationService.create(reservation);
    }

    @GetMapping
    @Operation(summary = "Lister les réservations")
    @ApiResponse(responseCode = "200", description = "Liste des réservations")
    public List<ReservationResponseDto> findAll() {
        return reservationService.findAllDto();
    }

    @GetMapping("/client/{idClient}")
    @Operation(summary = "Lister les réservations d'un client")
    @ApiResponses({@ApiResponse(responseCode = "200", description = "Réservations du client")})
    public List<ReservationResponseDto> findByClientId(
            @Parameter(description = "Identifiant du client") @PathVariable Long idClient) {
        return reservationService.findByClientId(idClient);
    }

    @GetMapping("/jpql/client/{idClient}")
    @Operation(summary = "Lister les réservations d'un client via JPQL")
    @ApiResponse(responseCode = "200", description = "Réservations du client")
    public List<ReservationResponseDto> getReservationsByClient(
            @Parameter(description = "Identifiant du client") @PathVariable Long idClient) {
        return reservationService.getReservationsByClient(idClient);
    }

    @GetMapping("/debut-apres")
    @Operation(summary = "Rechercher les réservations après une date de début")
    @ApiResponse(responseCode = "200", description = "Réservations correspondantes")
    public List<ReservationResponseDto> findByDateDebutAfter(
            @Parameter(description = "Date de début exclusive, format ISO yyyy-MM-dd")
            @RequestParam("date") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.findByDateDebutAfter(date);
    }

    @GetMapping("/fin-avant")
    @Operation(summary = "Rechercher les réservations avant une date de fin")
    @ApiResponse(responseCode = "200", description = "Réservations correspondantes")
    public List<ReservationResponseDto> findByDateFinBefore(
            @Parameter(description = "Date de fin exclusive, format ISO yyyy-MM-dd")
            @RequestParam("date") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.findByDateFinBefore(date);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtenir une réservation par son identifiant")
    @ApiResponses({@ApiResponse(responseCode = "200", description = "Réservation trouvée"),
            @ApiResponse(responseCode = "404", description = "Réservation introuvable")})
        public tn.esprit.autoloc.entity.Reservation findById(
            @Parameter(description = "Identifiant de la réservation") @PathVariable Long id) {
        return reservationService.findById(id);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier une réservation")
    @ApiResponses({@ApiResponse(responseCode = "200", description = "Réservation modifiée"),
            @ApiResponse(responseCode = "400", description = "Requête invalide"),
            @ApiResponse(responseCode = "404", description = "Réservation introuvable")})
        public tn.esprit.autoloc.entity.Reservation update(
            @Parameter(description = "Identifiant de la réservation") @PathVariable Long id,
            @RequestBody tn.esprit.autoloc.entity.Reservation reservation) {
        return reservationService.update(id, reservation);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Supprimer une réservation")
    @ApiResponses({@ApiResponse(responseCode = "204", description = "Réservation supprimée"),
            @ApiResponse(responseCode = "404", description = "Réservation introuvable")})
    public void deleteById(@Parameter(description = "Identifiant de la réservation") @PathVariable Long id) {
        reservationService.deleteById(id);
    }
}
