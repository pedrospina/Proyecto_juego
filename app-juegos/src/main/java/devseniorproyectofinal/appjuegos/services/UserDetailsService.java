package devseniorproyectofinal.appjuegos.services;

import java.util.List;

import devseniorproyectofinal.appjuegos.model.DTOs.request.UserDetailsRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.UserDetailsResponseDTO;

public interface UserDetailsService {
    
    // Metodo de Create
    UserDetailsResponseDTO create(UserDetailsRequestDTO userDetailsResquest);

    // Metodo de Read for Id
    UserDetailsResponseDTO readById(Long id);

    // Metodo de Read All
    List<UserDetailsResponseDTO> readAll();

    // Metodo de actualizar
    UserDetailsResponseDTO update(Long id, UserDetailsRequestDTO userRequestDTO);

    // Metodo de eliminar
    void delete(Long id);

}
