package devseniorproyectofinal.appjuegos.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;

import devseniorproyectofinal.appjuegos.model.DTOs.request.UserDetailsRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.UserDetailsResponseDTO;
import devseniorproyectofinal.appjuegos.model.entity.UserDetails;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface UserDetailsMapper {
    
    // Maper para devolver una entidad de un request
    @Mapping(target = "idUser", ignore = true)

    UserDetails toEntity(UserDetailsRequestDTO dto);

    // Mapea para devolver un response
    UserDetailsResponseDTO toResponseDTO(UserDetails userDetails);

}
