package devseniorproyectofinal.appjuegos.services.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import devseniorproyectofinal.appjuegos.mapper.ProductMapper;
import devseniorproyectofinal.appjuegos.model.DTOs.request.ProductRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.ProductResponseDTO;
import devseniorproyectofinal.appjuegos.model.enums.TypeProductEnum;
import devseniorproyectofinal.appjuegos.repository.ProductRepository;
import devseniorproyectofinal.appjuegos.services.ProductService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @Override
    public ProductResponseDTO createProduct(ProductRequestDTO productRequestDTO) {

        var entity = productMapper.toEntity(productRequestDTO);

        var entitySaved = productRepository.save(entity);

        return productMapper.toResponseDTO(entitySaved);

    }

    @Override
    public ProductResponseDTO readProductById(Long id) {

        var entity = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        return productMapper.toResponseDTO(entity);
    }

    @Override
    public ProductResponseDTO readProductByName(String name) {

        var entity = productRepository.findByNameProduct(name)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        return productMapper.toResponseDTO(entity);
    }

    @Override
    public List<ProductResponseDTO> readProductByNameContaining(String name) {

        var entities = productRepository.findByNameProductContaining(name);

        return entities.stream()
                .map(productMapper::toResponseDTO)
                .toList();

    }

    @Override
    public List<ProductResponseDTO> readProductByTypeProduct(TypeProductEnum typeProduct) {

        var entities = productRepository.findByTypeProductTypeProduct(typeProduct);

        return entities.stream()
                .map(productMapper::toResponseDTO)
                .toList();

    }

    @Override
    public ProductResponseDTO readProductByPrice(double price) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'readProductByPrice'");
    }

    @Override
    public Iterable<ProductResponseDTO> readAllProducts() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'readAllProducts'");
    }

}