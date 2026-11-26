package tn.esprit.tpautoloc.web.validator;

import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;
import tn.esprit.tpautoloc.web.dto.ReservationRequestDTO;

import java.time.LocalDate;

/**
 * Validateur Spring dédié à la cohérence des dates d'une réservation.
 *
 * <p>Règles métier vérifiées :
 * <ul>
 *   <li>La date de début doit être aujourd'hui ou dans le futur.</li>
 *   <li>La date de fin doit être strictement postérieure à la date de début.</li>
 * </ul>
 *
 * <p>Les contraintes individuelles (non-nullité, format) sont déjà couvertes
 * par Bean Validation (@FutureOrPresent, @Future, @NotNull) ; ce validateur
 * intervient uniquement sur la cohérence inter-champs.
 */
@Component
public class ReservationRequestValidator implements Validator {

    @Override
    public boolean supports(Class<?> classe) {
        return ReservationRequestDTO.class.equals(classe);
    }

    @Override
    public void validate(Object target, Errors errors) {
        ReservationRequestDTO dto = (ReservationRequestDTO) target;

        // Les deux champs sont obligatoires via @NotNull — on ne revalide pas leur nullité.
        if (dto.getDateDebut() == null || dto.getDateFin() == null) {
            return;
        }

        // Règle 1 : la date de début ne peut pas être dans le passé.
        if (dto.getDateDebut().isBefore(LocalDate.now())) {
            errors.rejectValue(
                    "dateDebut",
                    "reservation.dateDebut.passee",
                    "La date de début doit être aujourd'hui ou dans le futur");
        }

        // Règle 2 : la date de fin doit être strictement postérieure à la date de début.
        if (!dto.getDateFin().isAfter(dto.getDateDebut())) {
            errors.rejectValue(
                    "dateFin",
                    "reservation.dates.invalides",
                    "La date de fin doit être strictement postérieure à la date de début");
        }
    }
}
