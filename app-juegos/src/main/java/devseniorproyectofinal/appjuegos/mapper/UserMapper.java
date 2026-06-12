package devseniorproyectofinal.appjuegos.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;

import devseniorproyectofinal.appjuegos.model.DTOs.request.UserRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.UserResponseDTO;
import devseniorproyectofinal.appjuegos.model.entity.User;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface UserMapper {
    
    // Maper para devolver una entidad de un request
    @Mapping(target = "idUser", ignore = true)
    @Mapping(target = "typeUser.idTypeUser", source = "idTypeUser")

    User toEntity(UserRequestDTO dto);

    // Mapea para devolver un response
    @Mapping(target = "typeUser", source = "typeUser.typeUser")

    UserResponseDTO toResponseDTO(User user);

}