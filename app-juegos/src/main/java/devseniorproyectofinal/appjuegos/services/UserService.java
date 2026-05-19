package devseniorproyectofinal.appjuegos.services;

import java.util.List;

import org.jspecify.annotations.Nullable;

import devseniorproyectofinal.appjuegos.model.DTOs.request.UserRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.UserResponseDTO;

public interface UserService {
    
    // Metodo de Create
    UserResponseDTO create(UserRequestDTO userResquest);

    // Metodo de Read for Id
    UserResponseDTO readById(Long id);

    // Metodo de Read All
    List<UserResponseDTO> readAll();

    UserResponseDTO update(Long id, UserRequestDTO userRequestDTO);

    void delete(Long id);

}
