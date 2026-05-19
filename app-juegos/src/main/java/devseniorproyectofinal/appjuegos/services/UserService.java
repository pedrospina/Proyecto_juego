package devseniorproyectofinal.appjuegos.services;

import devseniorproyectofinal.appjuegos.model.DTOs.request.UserRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.UserResponseDTO;

public interface UserService {
    
    UserResponseDTO create(UserRequestDTO userResquest);

}
