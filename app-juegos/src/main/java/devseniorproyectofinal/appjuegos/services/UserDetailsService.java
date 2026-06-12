package devseniorproyectofinal.appjuegos.services;

import devseniorproyectofinal.appjuegos.model.DTOs.request.UserDetailsRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.UserDetailsResponseDTO;

public interface UserDetailsService {
    
    // Metodo de Create
    UserDetailsResponseDTO create(UserDetailsRequestDTO userDetailsResquest);

    // // Metodo de Read for Id
    // UserResponseDTO readById(Long id);

    // // Metodo de Read All
    // List<UserResponseDTO> readAll();

    // UserResponseDTO update(Long id, UserRequestDTO userRequestDTO);

    // void delete(Long id);

}
