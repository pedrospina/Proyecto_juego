package devseniorproyectofinal.appjuegos.mapper;

import devseniorproyectofinal.appjuegos.model.DTOs.request.ProductDetailsResquestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.request.ProductRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.ProductResponseDTO;
import devseniorproyectofinal.appjuegos.model.entity.Product;
import devseniorproyectofinal.appjuegos.model.entity.ProductDetails;
import devseniorproyectofinal.appjuegos.model.entity.TypeProduct;
import devseniorproyectofinal.appjuegos.model.enums.TypeProductEnum;
import java.math.BigDecimal;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-07-26T18:10:29-0500",
    comments = "version: 1.6.3, compiler: Eclipse JDT (IDE) 3.46.100.v20260624-0231, environment: Java 21.0.11 (Eclipse Adoptium)"
)
@Component
public class ProductMapperImpl implements ProductMapper {

    @Override
    public Product toEntity(ProductRequestDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Product.ProductBuilder product = Product.builder();

        product.typeProduct( productRequestDTOToTypeProduct( dto ) );
        product.productDetails( productDetailsResquestDTOToProductDetails( dto.productDetailsRequestDTO() ) );
        product.nameProduct( dto.nameProduct() );
        product.stock( dto.stock() );

        return product.build();
    }

    @Override
    public ProductResponseDTO toResponseDTO(Product product) {
        if ( product == null ) {
            return null;
        }

        String name = null;
        String typeProduct = null;
        String description = null;
        double price = 0.0d;
        String reference = null;
        int stock = 0;

        name = product.getNameProduct();
        TypeProductEnum typeProduct1 = productTypeProductTypeProduct( product );
        if ( typeProduct1 != null ) {
            typeProduct = typeProduct1.name();
        }
        description = productProductDetailsDescription( product );
        BigDecimal price1 = productProductDetailsPrice( product );
        if ( price1 != null ) {
            price = price1.doubleValue();
        }
        reference = productProductDetailsReference( product );
        stock = product.getStock();

        ProductResponseDTO productResponseDTO = new ProductResponseDTO( name, typeProduct, description, price, stock, reference );

        return productResponseDTO;
    }

    protected TypeProduct productRequestDTOToTypeProduct(ProductRequestDTO productRequestDTO) {
        if ( productRequestDTO == null ) {
            return null;
        }

        TypeProduct.TypeProductBuilder typeProduct = TypeProduct.builder();

        typeProduct.idTypeProduct( productRequestDTO.idTypeProduct() );

        return typeProduct.build();
    }

    protected ProductDetails productDetailsResquestDTOToProductDetails(ProductDetailsResquestDTO productDetailsResquestDTO) {
        if ( productDetailsResquestDTO == null ) {
            return null;
        }

        ProductDetails.ProductDetailsBuilder productDetails = ProductDetails.builder();

        productDetails.description( productDetailsResquestDTO.description() );
        productDetails.price( productDetailsResquestDTO.price() );
        productDetails.reference( productDetailsResquestDTO.reference() );

        return productDetails.build();
    }

    private TypeProductEnum productTypeProductTypeProduct(Product product) {
        TypeProduct typeProduct = product.getTypeProduct();
        if ( typeProduct == null ) {
            return null;
        }
        return typeProduct.getTypeProduct();
    }

    private String productProductDetailsDescription(Product product) {
        ProductDetails productDetails = product.getProductDetails();
        if ( productDetails == null ) {
            return null;
        }
        return productDetails.getDescription();
    }

    private BigDecimal productProductDetailsPrice(Product product) {
        ProductDetails productDetails = product.getProductDetails();
        if ( productDetails == null ) {
            return null;
        }
        return productDetails.getPrice();
    }

    private String productProductDetailsReference(Product product) {
        ProductDetails productDetails = product.getProductDetails();
        if ( productDetails == null ) {
            return null;
        }
        return productDetails.getReference();
    }
}
