package tn.esprit.autoloc.service;

import tn.esprit.autoloc.entity.Reservation;
import tn.esprit.autoloc.web.dto.ReservationResponseDto;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;

public interface IReservationService {
        List<ReservationResponseDto> getReservationsByClient(Long idClient);
    List<ReservationResponseDto> findAllDto();
    List<ReservationResponseDto> findByClientId(Long idClient);
    List<ReservationResponseDto> findByDateDebutAfter(LocalDate date);
    List<ReservationResponseDto> findByDateFinBefore(LocalDate date);
    Reservation create(Reservation entite);
    Reservation findById(Long id);
    List<Reservation> findAll();
    Reservation update(Long id, Reservation entite);
    void deleteById(Long id);
}
