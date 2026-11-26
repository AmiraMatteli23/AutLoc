package tn.esprit.tpautoloc.service.factory;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import tn.esprit.tpautoloc.domain.Reservation;
import tn.esprit.tpautoloc.service.strategy.ITarificationStrategy;
import tn.esprit.tpautoloc.service.strategy.TarifLongueDureeStrategy;
import tn.esprit.tpautoloc.service.strategy.TarifStandardStrategy;
import tn.esprit.tpautoloc.service.strategy.TarifWeekendStrategy;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class TarificationStrategyFactoryTest {

    private TarificationStrategyFactory factory;
    private TarifStandardStrategy standard;
    private TarifWeekendStrategy weekend;
    private TarifLongueDureeStrategy longueDuree;

    @BeforeEach
    void setUp() {
        standard = new TarifStandardStrategy();
        weekend = new TarifWeekendStrategy();
        longueDuree = new TarifLongueDureeStrategy();
        factory = new TarificationStrategyFactory(List.of(standard, weekend, longueDuree));
    }

    @Test
    void doitRetournerLongueDureePour7JoursOuPlus() {
        Reservation reservation = Reservation.builder()
                .dateDebut(LocalDate.of(2024, 1, 1))
                .dateFin(LocalDate.of(2024, 1, 8))
                .build();

        ITarificationStrategy resultat = factory.resoudre(reservation);

        assertThat(resultat).isInstanceOf(TarifLongueDureeStrategy.class);
        assertThat(resultat.getCode()).isEqualTo("LONGUE_DUREE");
    }

    @Test
    void doitRetournerLongueDureePourExactement7Jours() {
        Reservation reservation = Reservation.builder()
                .dateDebut(LocalDate.of(2024, 5, 1))
                .dateFin(LocalDate.of(2024, 5, 8))
                .build();

        ITarificationStrategy resultat = factory.resoudre(reservation);

        assertThat(resultat).isInstanceOf(TarifLongueDureeStrategy.class);
        assertThat(resultat.getCode()).isEqualTo("LONGUE_DUREE");
    }

    @Test
    void doitRetournerWeekendPourCourtSejourVendredi() {
        LocalDate vendredi = LocalDate.of(2024, 3, 8);
        assertThat(vendredi.getDayOfWeek()).isEqualTo(DayOfWeek.FRIDAY);

        Reservation reservation = Reservation.builder()
                .dateDebut(vendredi)
                .dateFin(LocalDate.of(2024, 3, 10))
                .build();

        ITarificationStrategy resultat = factory.resoudre(reservation);

        assertThat(resultat).isInstanceOf(TarifWeekendStrategy.class);
        assertThat(resultat.getCode()).isEqualTo("WEEKEND");
    }

    @Test
    void doitRetournerStandardPourMoyenneDuree() {
        Reservation reservation = Reservation.builder()
                .dateDebut(LocalDate.of(2024, 3, 4))
                .dateFin(LocalDate.of(2024, 3, 8))
                .build();

        ITarificationStrategy resultat = factory.resoudre(reservation);

        assertThat(resultat).isInstanceOf(TarifStandardStrategy.class);
        assertThat(resultat.getCode()).isEqualTo("STANDARD");
    }
}
