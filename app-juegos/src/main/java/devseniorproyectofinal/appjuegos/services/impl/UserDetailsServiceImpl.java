package devseniorproyectofinal.appjuegos.services.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import devseniorproyectofinal.appjuegos.mapper.UserDetailsMapper;
import devseniorproyectofinal.appjuegos.model.DTOs.request.UserDetailsRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.UserDetailsResponseDTO;
import devseniorproyectofinal.appjuegos.model.entity.UserDetails;
import devseniorproyectofinal.appjuegos.repository.UserDetailsRepository;
import devseniorproyectofinal.appjuegos.services.UserDetailsService;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserDetailsRepository userDetailsRepository;
    private final UserDetailsMapper userDetailsMapper;

    @Override
    @Transactional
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
    @Transactional
    public UserDetailsResponseDTO readById(Long id) {

        // Obtenemos la entidad por id
        var userDetailsResponse = userDetailsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Error en el Id"));

        // mapeamos y retornamos el reponse
        return userDetailsMapper.toResponseDTO(userDetailsResponse);

    }

    @Override
    @Transactional
    public List<UserDetailsResponseDTO> readAll() {

        List<UserDetails> listUsersDatils = userDetailsRepository.findAll();

        return listUsersDatils.stream()
                .map(userDetailsMapper::toResponseDTO)
                .toList();

    }

    @Override
    @Transactional
    public UserDetailsResponseDTO update(Long id, UserDetailsRequestDTO userDetailsRequestDTO) {
        
        var userDetailsToUpdate = userDetailsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Error en el Id"));

        // Actualizamos los campos del usuario
        userDetailsToUpdate.setName(userDetailsRequestDTO.name());
        userDetailsToUpdate.setLastName(userDetailsRequestDTO.lastName());
        userDetailsToUpdate.setEmail(userDetailsRequestDTO.email());
        userDetailsToUpdate.setAddress(userDetailsRequestDTO.address());
        userDetailsToUpdate.setPhone(userDetailsRequestDTO.phone());
        userDetailsToUpdate.setCity(userDetailsRequestDTO.city());

        // Guardamos el usuario actualizado
        var updatedDetailsUser = userDetailsRepository.save(userDetailsToUpdate);

        // Retornamos el usuario actualizado mapeado a DTO response
        return userDetailsMapper.toResponseDTO(updatedDetailsUser);

    }

    @Override
    public void delete(Long id) {

        var userDetailsEntity = userDetailsRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Error en el Id"));

        userDetailsRepository.delete(userDetailsEntity);
    }

}
