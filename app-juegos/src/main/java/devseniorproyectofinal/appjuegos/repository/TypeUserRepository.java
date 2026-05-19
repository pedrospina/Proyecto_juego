package devseniorproyectofinal.appjuegos.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import devseniorproyectofinal.appjuegos.model.entity.TypeUser;

@Repository
public interface TypeUserRepository extends JpaRepository<TypeUser,Long>{
    
    Optional<TypeUser> findById(Long id);

    List<TypeUser> findAll();

}
