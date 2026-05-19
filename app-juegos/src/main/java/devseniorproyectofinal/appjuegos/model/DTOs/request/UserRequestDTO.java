package devseniorproyectofinal.appjuegos.model.DTOs.request;

import jakarta.validation.constraints.*;

public record UserRequestDTO(

    @NotBlank(message = "User name es obligatorio")
    @Pattern(regexp = "^[A-Z]{2,50}$")
    String username,

    @NotBlank(message = "Password es obligatorio")
    @Pattern(regexp = "^[a-zA-Z0-9@$._!#]{8,15}$")
    String password,

    @NotNull(message = "Type user es obligatorio")
    Long idTypeUser

) {
    
}
