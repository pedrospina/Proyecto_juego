package devseniorproyectofinal.appjuegos.services.impl;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import devseniorproyectofinal.appjuegos.mapper.UserMapper;
import devseniorproyectofinal.appjuegos.model.DTOs.request.UserRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.UserResponseDTO;
import devseniorproyectofinal.appjuegos.model.entity.User;
import devseniorproyectofinal.appjuegos.repository.TypeUserRepository;
import devseniorproyectofinal.appjuegos.repository.UserRepository;
import devseniorproyectofinal.appjuegos.services.UserService;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class UserServiceImpl implements UserService{

    private final UserRepository userRepository;
    private final TypeUserRepository typeUserRepository;
    private final UserMapper userMapper;

    @Override
    @Transactional
    public UserResponseDTO create(UserRequestDTO userResquest) {

        // Hacemos el mapeo para la cracion de la entidad
        var userEntity = userMapper.toEntity(userResquest);

        // Asigno directamente el TypeUser
        userEntity.setTypeUser(typeUserRepository.findById(userResquest.idTypeUser())
            .orElseThrow(() -> new RuntimeException("El id es incorrecto")));

        // En este punto se puede encriptar la contraseña

        // Creamos el usuario y guardamos el retorno de esta funcion
        var savedUser = userRepository.save(userEntity);

        // Hacemos el mapeo para el DTO response y retornamos
        return userMapper.toResponseDTO(savedUser);

    }

    @Override
    @Transactional
    public UserResponseDTO readById(Long id) {

        // Recibimos el user neto
        var userResponse = userRepository.findById(id).
            orElseThrow(() -> new RuntimeException("Error en el Id"));

        // Mapeamos y retornamos el response
        return userMapper.toResponseDTO(userResponse);
    }

    @Override
    @Transactional
    public List<UserResponseDTO> readAll() {

        List<User> listUsers = userRepository.findAll();

        return listUsers.stream()
            .map(userMapper::toResponseDTO)
            .toList();

    }

    @Override
    @Transactional
    public UserResponseDTO update(Long id, UserRequestDTO userRequestDTO) {
        var userToUpdate = userRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Error en el Id"));

        // Actualizamos los campos del usuario
        userToUpdate.setUsername(userRequestDTO.username());
        userToUpdate.setPassword(userRequestDTO.password());
        userToUpdate.setTypeUser(typeUserRepository.findById(userRequestDTO.idTypeUser())
            .orElseThrow(() -> new RuntimeException("El id es incorrecto")));

        // Guardamos el usuario actualizado
        var updatedUser = userRepository.save(userToUpdate);

        // Retornamos el usuario actualizado mapeado a DTO response
        return userMapper.toResponseDTO(updatedUser);
    }

    @Override
    public void delete(Long id) {
        var userToDelete = userRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Error en el Id"));

        userRepository.delete(userToDelete);
    }
    
}
