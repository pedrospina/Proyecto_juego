package devseniorproyectofinal.appjuegos.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;

import devseniorproyectofinal.appjuegos.model.DTOs.request.SupplierRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.SupplierResponseDTO;
import devseniorproyectofinal.appjuegos.model.entity.Supplier;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface SupplierMapper {
    
    // Mapper de Request -> Entity
    @Mapping(target = "idSupplier", ignore = true)
    @Mapping(target = "nit", expression = "java(dto.nit() + \"-\" + dto.numberVerf())")
    Supplier toEntity(SupplierRequestDTO dto);

    // Mapper de Entity -> Response
    SupplierResponseDTO toResponse(Supplier entity);

}
