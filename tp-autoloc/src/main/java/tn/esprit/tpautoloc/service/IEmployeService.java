package tn.esprit.tpautoloc.service;

import java.util.List;
import tn.esprit.tpautoloc.web.dto.EmployeDTO;

public interface IEmployeService {

    EmployeDTO create(EmployeDTO dto);           // refuse un id non null

    EmployeDTO findById(Long id);                // ResourceNotFoundException si absent

    List<EmployeDTO> findAll();

    EmployeDTO update(Long id, EmployeDTO dto);  // charge l'existant, recopie, save

    void deleteById(Long id);                    // ResourceNotFoundException si absent

    /** Affecte l'employé à l'agence donnée.
     *  Lève ResourceNotFoundException si l'un des deux est introuvable. */
    void affecterEmployeAAgence(Long employeId, Long agenceId);

    /** Désaffecte l'employé de son agence courante.
     *  Lève ResourceNotFoundException si l'employé est introuvable. */
    void desaffecterEmployeDeAgence(Long employeId);
}
