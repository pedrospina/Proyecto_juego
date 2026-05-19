package devseniorproyectofinal.appjuegos.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import devseniorproyectofinal.appjuegos.model.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Busqueda por el id del user
    Optional<User> findById(Long id);

    // Busqueda por el email del user
    List<User> findAll();

}