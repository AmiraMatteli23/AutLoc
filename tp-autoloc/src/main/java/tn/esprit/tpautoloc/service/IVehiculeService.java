package tn.esprit.tpautoloc.service;

import java.util.List;
import tn.esprit.tpautoloc.web.dto.VehiculeDTO;

public interface IVehiculeService {

    VehiculeDTO create(VehiculeDTO dto);           // refuse un id non null

    VehiculeDTO findById(Long id);                 // ResourceNotFoundException si absent

    List<VehiculeDTO> findAll();

    VehiculeDTO update(Long id, VehiculeDTO dto);  // charge l'existant, recopie, save

    void deleteById(Long id);                      // ResourceNotFoundException si absent

    /** Affecte le véhicule à l'agence donnée.
     *  Lève ResourceNotFoundException si l'un des deux est introuvable. */
    void affecterVehiculeAAgence(Long vehiculeId, Long agenceId);

    /** Désaffecte le véhicule de son agence courante.
     *  Lève ResourceNotFoundException si le véhicule est introuvable. */
    void desaffecterVehiculeDeAgence(Long vehiculeId);
}
