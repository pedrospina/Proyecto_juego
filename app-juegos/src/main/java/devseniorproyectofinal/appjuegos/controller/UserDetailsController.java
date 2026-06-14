package devseniorproyectofinal.appjuegos.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import devseniorproyectofinal.appjuegos.model.DTOs.request.UserDetailsRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.UserDetailsResponseDTO;
import devseniorproyectofinal.appjuegos.services.UserDetailsService;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users/details")
public class UserDetailsController {

    // Inyeccion del servicio de User
    private final UserDetailsService userDetailsService;

    // Metodo para la creacion del detalle de usuario C -> Create
    @PostMapping("/register")
    public ResponseEntity<UserDetailsResponseDTO> userDetailsCreate(@RequestBody UserDetailsRequestDTO userDetailsRequestDTO){
        return ResponseEntity.ok(userDetailsService.create(userDetailsRequestDTO));
    }

    // Metodo para la lectura de datos del UserDatails R -> Read for ID
    @GetMapping("view/{id}")
    public ResponseEntity<UserDetailsResponseDTO> userDetailsReadById(@PathVariable Long id){
        return ResponseEntity.ok(userDetailsService.readById(id));
    }

    // Metodo para la lectura de datos del UserDetails R -> ReadAll
    @GetMapping("/view/users")
    public List<UserDetailsResponseDTO> userReadAll(){
        return userDetailsService.readAll();
    }

    // Metodo para la actualizar datos del User U -> Update

    @PutMapping("/update/{id}")
    public ResponseEntity<UserDetailsResponseDTO> userDetailsUpdate(@PathVariable Long id, @RequestBody UserDetailsRequestDTO userDetailsRequestDTO){
        return ResponseEntity.ok(userDetailsService.update(id, userDetailsRequestDTO));
    }

    // Metodo para eliminar datos del User D -> Delete

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> userDetailsDelete(@PathVariable Long id){
        userDetailsService.delete(id);
        return ResponseEntity.noContent().build();
    }
    
}
