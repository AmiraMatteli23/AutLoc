package tn.esprit.tpautoloc.web.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.tpautoloc.domain.enums.StatutReservation;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * DTO utilisé en sortie pour exposer les informations d'une réservation.
 * Inclut des données dénormalisées provenant des associations Client et Véhicule.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReservationResponseDTO {

    private Long             id;
    private LocalDate        dateDebut;
    private LocalDate        dateFin;
    private StatutReservation statut;

    // Client (dénormalisé)
    private Long   clientId;
    private String clientNomComplet;

    // Véhicule (dénormalisé)
    private Long   vehiculeId;
    private String vehiculeImmatriculation;

    // Calculé côté service, non mappé directement
    private BigDecimal tarifEstime;
}
