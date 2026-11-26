package tn.esprit.tpautoloc.service.factory;

import org.springframework.stereotype.Component;
import tn.esprit.tpautoloc.domain.Reservation;
import tn.esprit.tpautoloc.service.strategy.ITarificationStrategy;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Patron GoF : FACTORY (sélection de stratégie).
 *
 * <p>Sélectionne dynamiquement la {@link ITarificationStrategy} adaptée
 * à une réservation selon sa durée et ses dates.
 *
 * <p>Toutes les implémentations Spring de {@link ITarificationStrategy}
 * sont injectées automatiquement et indexées par leur code.
 *
 * <p>Règles de sélection (dans cet ordre de priorité) :
 * <ol>
 *   <li>≥ 7 jours → <b>LONGUE_DUREE</b> (−20 %)</li>
 *   <li>La période couvre un week-end → <b>WEEKEND</b> (−10 %)</li>
 *   <li>Sinon → <b>STANDARD</b></li>
 * </ol>
 */
@Component
public class TarificationStrategyFactory {

    private static final int    SEUIL_LONGUE_DUREE = 7;    // jours
    private static final String CODE_LONGUE_DUREE  = "LONGUE_DUREE";
    private static final String CODE_WEEKEND        = "WEEKEND";
    private static final String CODE_STANDARD       = "STANDARD";

    /** Map code → stratégie, construite à l'injection pour une résolution O(1). */
    private final Map<String, ITarificationStrategy> strategies;

    public TarificationStrategyFactory(List<ITarificationStrategy> strategyList) {
        this.strategies = strategyList.stream()
                .collect(Collectors.toMap(ITarificationStrategy::getCode,
                                          Function.identity()));
    }

    /**
     * Résout et retourne la stratégie adaptée à la réservation.
     *
     * @param reservation la réservation à tarifer
     * @return la stratégie sélectionnée
     * @throws IllegalStateException si aucune stratégie n'est disponible pour le code résolu
     */
    public ITarificationStrategy resoudre(Reservation reservation) {
        String code = determinerCode(reservation);
        ITarificationStrategy strategie = strategies.get(code);
        if (strategie == null) {
            throw new IllegalStateException(
                    "Aucune stratégie enregistrée pour le code : " + code);
        }
        return strategie;
    }

    // ─── Logique de sélection ─────────────────────────────────────────────────

    private String determinerCode(Reservation reservation) {
        long jours = java.time.temporal.ChronoUnit.DAYS.between(
                reservation.getDateDebut(), reservation.getDateFin());

        if (jours >= SEUIL_LONGUE_DUREE) {
            return CODE_LONGUE_DUREE;
        }
        if (jours <= 3 && estWeekend(reservation)) {
            return CODE_WEEKEND;
        }
        return CODE_STANDARD;
    }

    /**
     * Vérifie si la période de réservation contient au moins un samedi ou un dimanche.
     *
     * @param reservation la réservation à tester
     * @return {@code true} si la période couvre un week-end
     */
    private boolean estWeekend(Reservation reservation) {
        LocalDate debut = reservation.getDateDebut();
        LocalDate fin   = reservation.getDateFin();

        // Parcours des jours de la période (fin exclue car c'est le jour de retour)
        LocalDate curseur = debut;
        while (!curseur.isAfter(fin)) {
            DayOfWeek jour = curseur.getDayOfWeek();
            if (jour == DayOfWeek.SATURDAY || jour == DayOfWeek.SUNDAY) {
                return true;
            }
            curseur = curseur.plusDays(1);
        }
        return false;
    }
}
