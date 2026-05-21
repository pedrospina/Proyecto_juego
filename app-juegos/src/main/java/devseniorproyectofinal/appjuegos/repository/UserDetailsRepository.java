package devseniorproyectofinal.appjuegos.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import devseniorproyectofinal.appjuegos.model.entity.UserDetails;

@Repository
public interface UserDetailsRepository extends JpaRepository<UserDetails,Long>{
    
    Optional<UserDetails> findById(Long id);

}
