package devseniorproyectofinal.appjuegos.services.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import devseniorproyectofinal.appjuegos.mapper.UserDetailsMapper;
import devseniorproyectofinal.appjuegos.model.DTOs.request.UserDetailsRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.UserDetailsResponseDTO;
import devseniorproyectofinal.appjuegos.repository.UserDetailsRepository;
import devseniorproyectofinal.appjuegos.services.UserDetailsService;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class UserDetailsServiceImpl implements UserDetailsService{

    private final UserDetailsRepository userDetailsRepository;
    private final UserDetailsMapper userDetailsMapper;

    @Override
    public UserDetailsResponseDTO create(UserDetailsRequestDTO userDetailsResquest) {
        
        // Hacemos el mapeo para la cracion de la entidad
        var userDetailsEntity = userDetailsMapper.toEntity(userDetailsResquest);

        // En este punto se puede encriptar la contraseña

        // Creamos el usuario y guardamos el retorno de esta funcion
        var savedUser = userDetailsRepository.save(userDetailsEntity);

        // Hacemos el mapeo para el DTO response y retornamos
        return userDetailsMapper.toResponseDTO(savedUser);
    }

    @Override
    public UserDetailsResponseDTO readById(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'readById'");
    }

    @Override
    public List<UserDetailsResponseDTO> readAll() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'readAll'");
    }

    @Override
    public UserDetailsResponseDTO update(Long id, UserDetailsRequestDTO userRequestDTO) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'update'");
    }

    @Override
    public void delete(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'delete'");
    }
    
}
