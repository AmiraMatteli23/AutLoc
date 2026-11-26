package tn.esprit.tpautoloc.service;

import java.util.List;
import tn.esprit.tpautoloc.web.dto.AgenceDTO;

public interface IAgenceService {

    AgenceDTO create(AgenceDTO dto);           // refuse un id non null

    AgenceDTO findById(Long id);               // ResourceNotFoundException si absent

    List<AgenceDTO> findAll();

    AgenceDTO update(Long id, AgenceDTO dto);  // charge l'existant, recopie, save

    void deleteById(Long id);                  // ResourceNotFoundException si absent
}
