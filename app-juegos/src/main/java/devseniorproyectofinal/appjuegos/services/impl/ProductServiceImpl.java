package devseniorproyectofinal.appjuegos.services.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import devseniorproyectofinal.appjuegos.mapper.ProductMapper;
import devseniorproyectofinal.appjuegos.model.DTOs.request.ProductRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.ProductResponseDTO;
import devseniorproyectofinal.appjuegos.model.entity.Product;
import devseniorproyectofinal.appjuegos.model.enums.TypeProductEnum;
import devseniorproyectofinal.appjuegos.repository.ProductRepository;
import devseniorproyectofinal.appjuegos.repository.TypeProductRepository;
import devseniorproyectofinal.appjuegos.services.ProductService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;
    private final TypeProductRepository typeProductRepository;

    @Override
    @Transactional
    public ProductResponseDTO createProduct(ProductRequestDTO productRequestDTO) {

        var entity = productMapper.toEntity(productRequestDTO);

        var typeProduct = typeProductRepository.findById(productRequestDTO.idTypeProduct())
                .orElseThrow(() -> new RuntimeException("Type Product not found"));

        var productDetails = entity.getProductDetails();

        entity.setTypeProduct(typeProduct);
        entity.setProductDetails(productDetails);

        var entitySaved = productRepository.save(entity);

        return productMapper.toResponseDTO(entitySaved);

    }

    @Override
    @Transactional
    public ProductResponseDTO readProductById(Long id) {

        var entity = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        return productMapper.toResponseDTO(entity);

    }

    @Override
    @Transactional
    public ProductResponseDTO readProductByName(String name) {

        var entity = productRepository.findByNameProduct(name)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        return productMapper.toResponseDTO(entity);

    }

    @Override
    @Transactional
    public List<ProductResponseDTO> readProductByNameContaining(String name) {

        var entities = productRepository.findByNameProductContaining(name);

        return entities.stream()
                .map(productMapper::toResponseDTO)
                .toList();

    }

    @Override
    @Transactional
    public List<ProductResponseDTO> readProductByTypeProduct(TypeProductEnum typeProduct) {

        var entities = productRepository.findByTypeProductTypeProduct(typeProduct);

        return entities.stream()
                .map(productMapper::toResponseDTO)
                .toList();

    }

    @Override
    @Transactional
    public List<ProductResponseDTO> readProductByPrice(double price) {

        var entities = productRepository.findByProductDetailsPrice(price);

        if (entities.isEmpty()) {
            throw new RuntimeException("Product not found");
        }

        return entities.stream()
                .map(productMapper::toResponseDTO)
                .toList();

    }

    @Override
    @Transactional
    public List<ProductResponseDTO> readProductByStock(int stock) {

        var entities = productRepository.findByStock(stock);

        if (entities.isEmpty()) {
            throw new RuntimeException("Product not found");
        }

        return entities.stream()
                .map(productMapper::toResponseDTO)
                .toList();

    }

    @Override
    @Transactional
    public Iterable<ProductResponseDTO> readAllProducts() {

        var entities = productRepository.findAll();

        return entities.stream()
                .map(productMapper::toResponseDTO)
                .toList();

    }

    @Override
    @Transactional
    public Product updateProduct(Long id, ProductRequestDTO productRequestDTO) {

        // var entity = productRepository.findById(id)
        // .orElseThrow(() -> new RuntimeException("Product not found for update"));

        // entity.setNameProduct(productRequestDTO.nameProduct());

        // var typeProduct =
        // typeProductRepository.findById(productRequestDTO.idTypeProduct())
        // .orElseThrow(() -> new RuntimeException("Type Product not found for
        // update"));

        // entity.setTypeProduct(typeProduct);
        // entity.setDescription(productRequestDTO.description());
        // entity.setPrice(productRequestDTO.price());
        // entity.setStock(productRequestDTO.stock());

        // var entityUpdated = productRepository.save(entity);

        // return entityUpdated;

        return null;

    }

    @Override
    public Product create2(ProductRequestDTO productRequestDTO) {

        var entity = productMapper.toEntity(productRequestDTO);

        var typeProduct = typeProductRepository.findById(productRequestDTO.idTypeProduct())
                .orElseThrow(() -> new RuntimeException("Type Product not found"));

        var productDetails = entity.getProductDetails();

        productDetails.setProduct(entity);

        entity.setTypeProduct(typeProduct);
        entity.setProductDetails(productDetails);

        var entitySaved = productRepository.save(entity);

        return entitySaved;

    }

}