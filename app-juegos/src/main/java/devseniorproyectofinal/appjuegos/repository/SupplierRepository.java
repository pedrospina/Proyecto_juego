package devseniorproyectofinal.appjuegos.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import devseniorproyectofinal.appjuegos.model.entity.Supplier;

@Repository
public interface SupplierRepository extends JpaRepository<Supplier,Long> {
    
    // Metodo para buscar un proveedor por su id
    Optional<Supplier> findById(Long id);

    // Metodo para buscar un proveedor por su nit
    Optional<Supplier> findByNit(String nit);

    // Metodo para buscar un proveedor por su empresa
    Optional<Supplier> findByCompany(String company);

    // Metodo para buscar un proveedor por su contacto
    List<Supplier> findByContactContaining(String contact);

    // Metodo para buscar un proveedor por su telefono de contacto
    Optional<Supplier> findByPhoneContact(String phoneContact);

    // Metodo para encontrar todo los proveedores
    List<Supplier> findAll();

    // Metodo para comprobar si existe un proveedor por su id
    boolean existsByNit(String nit);

}
