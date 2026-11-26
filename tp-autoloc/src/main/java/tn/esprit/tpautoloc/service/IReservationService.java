package tn.esprit.tpautoloc.service;

import java.util.List;
import tn.esprit.tpautoloc.domain.Client;
import tn.esprit.tpautoloc.domain.Reservation;
import tn.esprit.tpautoloc.web.dto.ReservationRequestDTO;
import tn.esprit.tpautoloc.web.dto.ReservationResponseDTO;

public interface IReservationService {

    /** Création différée via ReservationFactory — simple persistance pour l'instant. */
    ReservationResponseDTO create(ReservationRequestDTO dto);

    ReservationResponseDTO findById(Long id);     // ResourceNotFoundException si absent

    List<ReservationResponseDTO> findAll();

    ReservationResponseDTO update(Long id, ReservationRequestDTO dto);

    void deleteById(Long id);                     // ResourceNotFoundException si absent

    /** Crée une réservation pour un client et notifie tous les observateurs. */
    Reservation creerReservation(Client client);

    /** Annule une réservation existante et notifie tous les observateurs. */
    Reservation annulerReservation(Reservation reservation);
}
