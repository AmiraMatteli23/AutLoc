package tn.esprit.tpautoloc.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import tn.esprit.tpautoloc.domain.Equipement;
import tn.esprit.tpautoloc.domain.enums.CategorieVehicule;
import tn.esprit.tpautoloc.domain.enums.RoleEmploye;
import tn.esprit.tpautoloc.domain.enums.StatutVehicule;
import tn.esprit.tpautoloc.exception.ResourceNotFoundException;
import tn.esprit.tpautoloc.web.dto.AgenceDTO;
import tn.esprit.tpautoloc.web.dto.ClientDTO;
import tn.esprit.tpautoloc.web.dto.ContratDTO;
import tn.esprit.tpautoloc.web.dto.EmployeDTO;
import tn.esprit.tpautoloc.web.dto.VehiculeDTO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class ServiceTest {

    // --- Services guidés (Parties 2, 3, 4) ---
    @Autowired
    private IAgenceService agenceService;

    @Autowired
    private IClientService clientService;

    @Autowired
    private IVehiculeService vehiculeService;

    // --- Services choisis pour l'exercice autonome (Partie 5) ---
    @Autowired
    private IEmployeService employeService;

    @Autowired
    private IEquipementService equipementService;

    @Autowired
    private IContratService contratService;

    // =========================================================================
    // PARTIE 2 – Test guidé de AgenceService
    // =========================================================================
    @Test
    void testAgenceService() {
        System.out.println("==================================================");
        System.out.println("--- PARTIE 2 : TEST GUIDÉ DE AGENCE SERVICE ---");
        System.out.println("==================================================");

        // 1. Créer une instance d'AgenceDTO
        AgenceDTO agence = AgenceDTO.builder()
                .nom("Agence Tunis Centre")
                .adresse("Avenue Habib Bourguiba")
                .ville("Tunis")
                .telephone("71000000")
                .build();

        // 2. Enregistrer l'agence avec create()
        AgenceDTO saved = agenceService.create(agence);
        assertNotNull(saved, "L'agence enregistrée ne doit pas être null");
        assertNotNull(saved.getId(), "L'ID attribué par MySQL ne doit pas être null");

        // 3. Afficher l'objet retourné
        System.out.println("1. Agence enregistrée : [ID=" + saved.getId()
                + ", Nom=" + saved.getNom()
                + ", Ville=" + saved.getVille()
                + ", Adresse=" + saved.getAdresse()
                + ", Téléphone=" + saved.getTelephone() + "]");

        // 4. Afficher toutes les agences avec findAll()
        List<AgenceDTO> agences = agenceService.findAll();
        System.out.println("2. Toutes les agences (findAll) : " + agences.size() + " agence(s) trouvée(s)");
        assertTrue(agences.stream().anyMatch(a -> a.getId().equals(saved.getId())),
                "La liste doit contenir l'agence nouvellement enregistrée");

        // 5. Récupérer une agence avec findById() et afficher le résultat
        AgenceDTO found = agenceService.findById(saved.getId());
        System.out.println("3. Agence récupérée par findById(" + saved.getId() + ") : " + found.getNom() + " à " + found.getVille());
        assertEquals(saved.getNom(), found.getNom(), "Le nom doit correspondre");
        assertEquals(saved.getVille(), found.getVille(), "La ville doit correspondre");

        // 6. Afficher le nombre d'agences avec count() (via findAll().size())
        int countAvant = agenceService.findAll().size();
        System.out.println("4. Nombre total d'agences (count) : " + countAvant);

        // 7. Supprimer l'agence avec deleteById(), puis vérifier qu'elle n'existe plus
        Long idASupprimer = saved.getId();
        agenceService.deleteById(idASupprimer);
        System.out.println("5. Agence avec ID " + idASupprimer + " supprimée avec succès.");

        // Vérification de la suppression : findById doit lever ResourceNotFoundException
        assertThrows(ResourceNotFoundException.class, () -> agenceService.findById(idASupprimer),
                "L'agence supprimée ne doit plus être accessible");
        int countApres = agenceService.findAll().size();
        assertEquals(countAvant - 1, countApres, "Le nombre total d'agences doit avoir diminué de 1");
        System.out.println("6. Vérification : l'agence " + idASupprimer + " n'existe plus en base (ResourceNotFoundException confirmée).\n");
    }

    // =========================================================================
    // PARTIE 3 – Test guidé de ClientService
    // =========================================================================
    @Test
    void testClientService() {
        System.out.println("==================================================");
        System.out.println("--- PARTIE 3 : TEST GUIDÉ DE CLIENT SERVICE ---");
        System.out.println("==================================================");

        // 1. Créer deux clients
        ClientDTO client1 = ClientDTO.builder()
                .nom("Ben Ali")
                .prenom("Ahmed")
                .email("ahmed.benali@mail.com")
                .telephone("98000000")
                .numPermis("TN123456")
                .dateInscription(LocalDate.now())
                .build();

        ClientDTO client2 = ClientDTO.builder()
                .nom("Trabelsi")
                .prenom("Sara")
                .email("sara.trabelsi@mail.com")
                .telephone("22000000")
                .numPermis("TN654321")
                .dateInscription(LocalDate.of(2026, 1, 15))
                .build();

        // 2. Enregistrer les deux clients
        ClientDTO saved1 = clientService.create(client1);
        ClientDTO saved2 = clientService.create(client2);
        assertNotNull(saved1.getId(), "L'ID du client 1 ne doit pas être null");
        assertNotNull(saved2.getId(), "L'ID du client 2 ne doit pas être null");
        System.out.println("1. Clients enregistrés :");
        System.out.println("   - Client 1 : [ID=" + saved1.getId() + ", " + saved1.getPrenom() + " " + saved1.getNom() + ", Permis=" + saved1.getNumPermis() + "]");
        System.out.println("   - Client 2 : [ID=" + saved2.getId() + ", " + saved2.getPrenom() + " " + saved2.getNom() + ", Permis=" + saved2.getNumPermis() + "]");

        // 3. Afficher la liste avec findAll()
        List<ClientDTO> clients = clientService.findAll();
        System.out.println("2. Liste de tous les clients (findAll) : " + clients.size() + " client(s)");
        assertTrue(clients.size() >= 2, "La liste doit contenir au moins les 2 clients ajoutés");

        // 4. Rechercher un client avec findById()
        ClientDTO found = clientService.findById(saved1.getId());
        System.out.println("3. Client recherché par findById(" + saved1.getId() + ") : " + found.getPrenom() + " " + found.getNom() + " (" + found.getEmail() + ")");
        assertEquals("Ben Ali", found.getNom());
        assertEquals("ahmed.benali@mail.com", found.getEmail());

        // 5. Afficher le nombre de clients avec count()
        int totalClients = clientService.findAll().size();
        System.out.println("4. Nombre total de clients (count) : " + totalClients);

        // 6. Supprimer un client avec deleteById(), puis vérifier qu'il n'existe plus
        Long idClientSuppr = saved2.getId();
        clientService.deleteById(idClientSuppr);
        System.out.println("5. Client " + idClientSuppr + " (" + saved2.getPrenom() + " " + saved2.getNom() + ") supprimé.");

        assertThrows(ResourceNotFoundException.class, () -> clientService.findById(idClientSuppr),
                "Le client supprimé ne doit plus exister");
        System.out.println("6. Vérification : le client " + idClientSuppr + " n'existe plus (ResourceNotFoundException confirmée).\n");
    }

    // =========================================================================
    // PARTIE 4 – Test guidé de VehiculeService
    // =========================================================================
    @Test
    void testVehiculeService() {
        System.out.println("==================================================");
        System.out.println("--- PARTIE 4 : TEST GUIDÉ DE VEHICULE SERVICE ---");
        System.out.println("==================================================");

        // 1. Créer un véhicule
        VehiculeDTO vehicule = VehiculeDTO.builder()
                .immatriculation("234-TUN-5678")
                .marque("Peugeot")
                .modele("208")
                .categorie(CategorieVehicule.CITADINE)
                .tarifJournalier(new BigDecimal("95.00"))
                .statut(StatutVehicule.DISPONIBLE)
                .build();

        // 2. Enregistrer le véhicule
        VehiculeDTO saved = vehiculeService.create(vehicule);
        assertNotNull(saved.getId(), "L'ID du véhicule ne doit pas être null");
        System.out.println("1. Véhicule enregistré : [ID=" + saved.getId()
                + ", Immat=" + saved.getImmatriculation()
                + ", Marque=" + saved.getMarque()
                + ", Modèle=" + saved.getModele()
                + ", Catégorie=" + saved.getCategorie()
                + ", Tarif=" + saved.getTarifJournalier() + " DT"
                + ", Statut=" + saved.getStatut() + "]");

        // 3. Afficher tous les véhicules avec findAll()
        List<VehiculeDTO> vehicules = vehiculeService.findAll();
        System.out.println("2. Tous les véhicules (findAll) : " + vehicules.size() + " véhicule(s)");
        assertTrue(vehicules.stream().anyMatch(v -> v.getId().equals(saved.getId())));

        // 4. Rechercher un véhicule avec findById()
        VehiculeDTO found = vehiculeService.findById(saved.getId());
        System.out.println("3. Véhicule trouvé par findById(" + saved.getId() + ") : "
                + found.getMarque() + " " + found.getModele() + " (" + found.getImmatriculation() + ")");
        assertEquals("234-TUN-5678", found.getImmatriculation());
        assertEquals("Peugeot", found.getMarque());
        assertEquals(CategorieVehicule.CITADINE, found.getCategorie());

        // 5. Afficher le nombre de véhicules avec count()
        int totalVehicules = vehiculeService.findAll().size();
        System.out.println("4. Nombre total de véhicules (count) : " + totalVehicules);

        // 6. Supprimer le véhicule avec deleteById()
        Long idVehiculeSuppr = saved.getId();
        vehiculeService.deleteById(idVehiculeSuppr);
        System.out.println("5. Véhicule ID " + idVehiculeSuppr + " supprimé.");

        assertThrows(ResourceNotFoundException.class, () -> vehiculeService.findById(idVehiculeSuppr),
                "Le véhicule supprimé ne doit plus être trouvé");
        System.out.println("6. Vérification : le véhicule n'existe plus en base (ResourceNotFoundException confirmée).\n");
    }

    // =========================================================================
    // PARTIE 5 – Exercice autonome (3 services choisis)
    // 1. IEmployeService
    // 2. IEquipementService
    // 3. IContratService
    // =========================================================================

    // --- 5.1 Service Employé ---
    @Test
    void testAutonomeEmployeService() {
        System.out.println("===========================================================");
        System.out.println("--- PARTIE 5.1 : EXERCICE AUTONOME - EMPLOYE SERVICE ---");
        System.out.println("===========================================================");

        // Création
        EmployeDTO employe = EmployeDTO.builder()
                .nom("Gharbi")
                .prenom("Mohamed")
                .role(RoleEmploye.AGENT)
                .build();

        EmployeDTO saved = employeService.create(employe);
        assertNotNull(saved.getId(), "L'employé doit avoir un ID généré");
        System.out.println("1. Employé créé : [ID=" + saved.getId() + ", Nom=" + saved.getPrenom() + " " + saved.getNom() + ", Rôle=" + saved.getRole() + "]");

        // Lecture (findAll et findById)
        List<EmployeDTO> employes = employeService.findAll();
        System.out.println("2. Total employés (findAll) : " + employes.size());
        EmployeDTO found = employeService.findById(saved.getId());
        assertEquals("Gharbi", found.getNom());
        System.out.println("3. Employé relu avec succès via findById : " + found.getPrenom() + " " + found.getNom());

        // Suppression et vérification
        Long id = saved.getId();
        employeService.deleteById(id);
        System.out.println("4. Employé " + id + " supprimé.");
        assertThrows(ResourceNotFoundException.class, () -> employeService.findById(id));
        System.out.println("5. Vérification d'absence validée pour l'employé " + id + ".\n");
    }

    // --- 5.2 Service Équipement ---
    @Test
    void testAutonomeEquipementService() {
        System.out.println("==============================================================");
        System.out.println("--- PARTIE 5.2 : EXERCICE AUTONOME - EQUIPEMENT SERVICE ---");
        System.out.println("==============================================================");

        // Création
        Equipement equipement = new Equipement();
        equipement.setLibelle("GPS Navigation HD");

        Equipement saved = equipementService.create(equipement);
        assertNotNull(saved.getIdEquipement());
        System.out.println("1. Équipement créé : [ID=" + saved.getIdEquipement() + ", Libellé=" + saved.getLibelle() + "]");

        // Lecture
        List<Equipement> equipements = equipementService.findAll();
        System.out.println("2. Total équipements (findAll) : " + equipements.size());
        Equipement found = equipementService.findById(saved.getIdEquipement());
        assertEquals("GPS Navigation HD", found.getLibelle());
        System.out.println("3. Équipement relu via findById : " + found.getLibelle());

        // Suppression et vérification
        Long id = saved.getIdEquipement();
        equipementService.deleteById(id);
        System.out.println("4. Équipement " + id + " supprimé.");
        assertThrows(ResourceNotFoundException.class, () -> equipementService.findById(id));
        System.out.println("5. Vérification d'absence validée pour l'équipement " + id + ".\n");
    }

    // --- 5.3 Service Contrat ---
    @Test
    void testAutonomeContratService() {
        System.out.println("===========================================================");
        System.out.println("--- PARTIE 5.3 : EXERCICE AUTONOME - CONTRAT SERVICE ---");
        System.out.println("===========================================================");

        // Création
        ContratDTO contrat = ContratDTO.builder()
                .dateSignature(LocalDate.now())
                .montantTotal(new BigDecimal("450.00"))
                .valide(true)
                .build();

        ContratDTO saved = contratService.create(contrat);
        assertNotNull(saved.getId());
        System.out.println("1. Contrat créé : [ID=" + saved.getId()
                + ", Date=" + saved.getDateSignature()
                + ", Montant=" + saved.getMontantTotal() + " DT, Validé=" + saved.isValide() + "]");

        // Lecture
        List<ContratDTO> contrats = contratService.findAll();
        System.out.println("2. Total contrats (findAll) : " + contrats.size());
        ContratDTO found = contratService.findById(saved.getId());
        assertEquals(new BigDecimal("450.00"), found.getMontantTotal());
        System.out.println("3. Contrat relu via findById : Montant=" + found.getMontantTotal() + " DT");

        // Suppression et vérification
        Long id = saved.getId();
        contratService.deleteById(id);
        System.out.println("4. Contrat " + id + " supprimé.");
        assertThrows(ResourceNotFoundException.class, () -> contratService.findById(id));
        System.out.println("5. Vérification d'absence validée pour le contrat " + id + ".\n");
    }
}
