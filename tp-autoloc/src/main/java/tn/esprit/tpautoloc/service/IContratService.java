package tn.esprit.tpautoloc.service;

import java.util.List;
import tn.esprit.tpautoloc.web.dto.ContratDTO;

public interface IContratService {

    ContratDTO create(ContratDTO dto);           // refuse un id non null

    ContratDTO findById(Long id);                // ResourceNotFoundException si absent

    List<ContratDTO> findAll();

    ContratDTO update(Long id, ContratDTO dto);  // charge l'existant, recopie, save

    void deleteById(Long id);                    // ResourceNotFoundException si absent
}
