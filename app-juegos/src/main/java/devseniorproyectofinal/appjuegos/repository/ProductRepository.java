package devseniorproyectofinal.appjuegos.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import devseniorproyectofinal.appjuegos.model.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    
    // Buscar productos por ID
    Optional<Product> findByIdProduct(Long idProduct);

    // Buscar productos por nombre
    Optional<Product> findByNameProduct(String nameProduct);

    // Buscar productos por nombre que contiene
    List<Product> findByNameProductContaining(String nameProduct);

    // Buscar productos por tipo de producto
    Optional<Product> findByTypeProductIdTypeProduct(Long idTypeProduct);

    // Buscar productos por precio
    List<Product> findByPrice(double price);

    // Buscar productos por stock
    Optional<Product> findByStock(int stock);
    
}