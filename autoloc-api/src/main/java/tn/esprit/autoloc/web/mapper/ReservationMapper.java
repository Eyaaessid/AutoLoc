package tn.esprit.autoloc.web.mapper;

import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.entity.Reservation;
import tn.esprit.autoloc.web.dto.ReservationResponseDto;

@Mapper(componentModel = "spring")
public interface ReservationMapper {

    @Mapping(source = "idReservation", target = "id")
    @Mapping(source = "client.nom", target = "clientNom")
    @Mapping(source = "client.prenom", target = "clientPrenom")
    @Mapping(source = "vehicule.marque", target = "vehiculeMarque")
    @Mapping(source = "vehicule.modele", target = "vehiculeModele")
    @Mapping(source = "vehicule.immatriculation", target = "vehiculeImmatriculation")
    ReservationResponseDto toResponseDto(Reservation reservation);

    List<ReservationResponseDto> toResponseDtos(List<Reservation> reservations);
}
