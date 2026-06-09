package devseniorproyectofinal.appjuegos.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import devseniorproyectofinal.appjuegos.model.entity.UserDetails;

@Repository
public interface UserDetailsRepository extends JpaRepository<UserDetails, Long> {

    // Busqueda de un UserDetails por su id
    Optional<UserDetails> findById(Long id);

    // Búsquedas por nombre
    List<UserDetails> findByName(String name);

    // Búsqueda por apellido
    List<UserDetails> findByLastName(String lastName);

    // Búsqueda por dirección
    List<UserDetails> findByAddress(String address);
    
    // Busqueda por teléfono
    Optional<UserDetails> findByPhone(String phone);

    // Búsqueda por ciudad
    List<UserDetails> findByCity(String city);

    // Búsqueda por porción de dirección y nombre (case-insensitive)
    List<UserDetails> findByAddressContainingIgnoreCase(String partialAddress);

    // Busqueda por porción de nombre (case-insensitive)
    List<UserDetails> findByNameContainingIgnoreCase(String partialName);

    // Búsqueda combinada por nombre y apellido
    List<UserDetails> findByNameAndLastName(String name, String lastName);

}
