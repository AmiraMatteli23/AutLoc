package tn.esprit.tpautoloc.service;

import java.util.List;
import tn.esprit.tpautoloc.web.dto.ClientDTO;

public interface IClientService {

    ClientDTO create(ClientDTO dto);           // refuse un id non null

    ClientDTO findById(Long id);               // ResourceNotFoundException si absent

    List<ClientDTO> findAll();

    ClientDTO update(Long id, ClientDTO dto);  // charge l'existant, recopie, save

    void deleteById(Long id);                  // ResourceNotFoundException si absent
}
