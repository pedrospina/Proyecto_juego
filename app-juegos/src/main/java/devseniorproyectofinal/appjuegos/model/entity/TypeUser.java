package devseniorproyectofinal.appjuegos.model.entity;

import devseniorproyectofinal.appjuegos.model.TypeUserEnum;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
@Entity
@Table(name = "typeuser")
public class TypeUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idTypeUser;

    @Enumerated(EnumType.STRING)
    @Column(name="type_user", nullable = false)
    private TypeUserEnum typeUser;
<<<<<<< HEAD
=======
    
>>>>>>> 52f1f8ad6dc57b74992cb0b1b404cbd9cd0b62e8
}