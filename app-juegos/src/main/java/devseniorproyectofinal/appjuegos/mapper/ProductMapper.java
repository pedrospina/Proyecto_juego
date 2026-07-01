package devseniorproyectofinal.appjuegos.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;

import devseniorproyectofinal.appjuegos.model.DTOs.request.ProductRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.ProductResponseDTO;
import devseniorproyectofinal.appjuegos.model.entity.Product;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface ProductMapper {
    
    // Maper para devolver una entidad de un request
    @Mapping(target = "idProduct", ignore = true)
    @Mapping(target = "typeProduct.idTypeProduct", source = "idTypeProduct")
    Product toEntity(ProductRequestDTO dto);

    // Mapea para devolver un response
    @Mapping(target = "typeProduct", source = "typeProduct.idTypeProduct")
    @Mapping(target = "name", source = "nameProduct")
    ProductResponseDTO toResponseDTO(Product product);

}