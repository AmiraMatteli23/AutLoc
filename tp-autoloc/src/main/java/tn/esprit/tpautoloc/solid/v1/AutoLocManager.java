package tn.esprit.tpautoloc.solid.v1;

import tn.esprit.tpautoloc.domain.Reservation;
import tn.esprit.tpautoloc.domain.Vehicule;
import tn.esprit.tpautoloc.service.strategy.ITarificationStrategy;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Version refactorisée (v1) — applique le Strategy Pattern (GoF).
 *
 * <p>Principes SOLID respectés :
 * <ul>
 *   <li><b>SRP</b> : AutoLocManager ne calcule plus le prix lui-même —
 *       la responsabilité est déléguée à la stratégie.</li>
 *   <li><b>OCP</b> : ajouter un nouveau type de tarification = créer une nouvelle classe
 *       implémentant {@link ITarificationStrategy} sans toucher à ce code.</li>
 *   <li><b>DIP</b> : AutoLocManager dépend de l'abstraction (interface), pas des implémentations concrètes.</li>
 * </ul>
 *
 * <p>Pattern GoF utilisé : <b>Strategy</b>
 * <ul>
 *   <li>Context       : AutoLocManager</li>
 *   <li>Strategy      : ITarificationStrategy</li>
 *   <li>ConcreteStrategy : TarifStandardStrategy, TarifWeekendStrategy, TarifLongueDureeStrategy</li>
 * </ul>
 */
public class AutoLocManager {

    /** Map code → stratégie, construite à partir de la liste injectée par Spring. */
    private final Map<String, ITarificationStrategy> strategies;

    /**
     * Spring injecte automatiquement tous les beans ITarificationStrategy.
     * On les indexe par leur code pour une sélection O(1).
     */
    public AutoLocManager(List<ITarificationStrategy> strategies) {
        this.strategies = strategies.stream()
                .collect(Collectors.toMap(ITarificationStrategy::getCode,
                                          Function.identity()));
    }

    /**
     * Loue un véhicule en sélectionnant dynamiquement la stratégie de tarification.
     *
     * @param vehicule      le véhicule concerné
     * @param reservation   la réservation (dates, client…)
     * @param codeStrategie le code de la stratégie à appliquer ("STANDARD", "WEEKEND", "LONGUE_DUREE"…)
     * @param clientEmail   l'adresse e-mail du client
     */
    public void louerVehicule(Vehicule vehicule,
                              Reservation reservation,
                              String codeStrategie,
                              String clientEmail) {

        // ── 1. Sélection dynamique de la stratégie ──────────────────────────
        ITarificationStrategy strategie = strategies.get(codeStrategie);
        if (strategie == null) {
            throw new IllegalArgumentException(
                    "Stratégie de tarification inconnue : " + codeStrategie);
        }

        // ── 2. Délégation du calcul ──────────────────────────────────────────
        BigDecimal prix = strategie.calculerTarif(vehicule, reservation);

        // ── 3. Création du contrat (responsabilité isolée) ───────────────────
        System.out.println("Contrat créé");
        System.out.println("Prix total : " + prix);

        // ── 4. Notification (responsabilité isolée) ──────────────────────────
        envoyerEmail(clientEmail);

        // ── 5. Persistance (responsabilité isolée) ───────────────────────────
        enregistrerPaiement();
        sauvegarderContrat();
    }

    // ─── Ces méthodes restent ici pour l'instant ────────────────────────────
    // Note : pour respecter SRP à 100 %, elles seront déplacées dans des
    // services dédiés (NotificationService, PaiementService, ContratService).

    private void envoyerEmail(String email) {
        System.out.println("Email envoyé à " + email);
    }

    private void enregistrerPaiement() {
        System.out.println("Paiement enregistré");
    }

    private void sauvegarderContrat() {
        System.out.println("Contrat sauvegardé");
    }
}
