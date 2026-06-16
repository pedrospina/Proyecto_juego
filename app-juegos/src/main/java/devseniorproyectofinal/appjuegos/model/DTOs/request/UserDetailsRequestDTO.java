package devseniorproyectofinal.appjuegos.model.DTOs.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record UserDetailsRequestDTO(

    @NotBlank(message = "Name es obligatorio")
    @Pattern(regexp = "^[A-Z]{2,50}$")
    String id_order,

    @NotBlank(message = "Last Name es obligatorio")
    @Pattern(regexp = "^[A-Z]{2,50}$")
    String id_product,

    @NotBlank(message = "Quamtity es obligatorio")
    @Pattern(regexp = "(0-100)")
    Long quamtity,

    @NotBlank(message = "Number es obligatorio")
    @Pattern(regexp = "^(10000 - 1000000)$")
    Number unit_price

    
) {
}