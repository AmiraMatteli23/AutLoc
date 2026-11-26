package tn.esprit.tpautoloc.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import tn.esprit.tpautoloc.domain.Client;
import tn.esprit.tpautoloc.domain.Reservation;
import tn.esprit.tpautoloc.domain.enums.StatutReservation;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class ReservationServiceTest {

    @Autowired
    private IReservationService reservationService;

    @Test
    void doitNotifierObservateursLorsCreationReservation() {
        Client client = new Client();
        client.setNom("Ben Ali");
        client.setPrenom("Sami");
        client.setEmail("sami.benali@esprit.tn");
        client.setTelephone("22123456");

        Reservation reservation = reservationService.creerReservation(client);

        assertThat(reservation).isNotNull();
        assertThat(reservation.getStatut()).isEqualTo(StatutReservation.CONFIRMEE);
        assertThat(reservation.getClient()).isEqualTo(client);
    }

    @Test
    void doitNotifierObservateursLorsAnnulationReservation() {
        Client client = new Client();
        client.setNom("Ben Ali");
        client.setPrenom("Sami");
        client.setEmail("sami.benali@esprit.tn");
        client.setTelephone("22123456");

        Reservation reservation = reservationService.creerReservation(client);
        Reservation annulee = reservationService.annulerReservation(reservation);

        assertThat(annulee.getStatut()).isEqualTo(StatutReservation.ANNULEE);
    }
}
