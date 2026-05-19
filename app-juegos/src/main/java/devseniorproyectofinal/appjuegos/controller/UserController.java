package devseniorproyectofinal.appjuegos.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import devseniorproyectofinal.appjuegos.model.DTOs.request.UserRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.UserResponseDTO;
import devseniorproyectofinal.appjuegos.services.UserService;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController {

    // Inyeccion del servicio de User
    private final UserService userService;

    // Metodo para la creacion del usuario C -> Create
    @PostMapping("/register")
    public ResponseEntity<UserResponseDTO> userCreate(@RequestBody UserRequestDTO userRequestDTO){
        return ResponseEntity.ok(userService.create(userRequestDTO));
    }

    // Metodo para la lectura de datos del User R -> Read
    @GetMapping("/View")
    public ResponseEntity<UserResponseDTO> userRead(){
        return null;
    }

    // Metodo para la actualizar datos del User U -> Update
    // Metodo para eliminar datos del User D -> Delete
}
