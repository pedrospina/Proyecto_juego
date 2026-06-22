package devseniorproyectofinal.appjuegos.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record Nit(

    @NotBlank(message = "El nit no puede estar Vacio")
    @Pattern(regexp = "^[0-9]{9}$", message = "Nit debe contener 9 digitos")
    String nit,

    @NotBlank(message = "El digito de verificacion no puede estar Vacio")
    @Pattern(regexp = "^[0-9]$", message = "Dverf debe contener 1 digito")
    String digitoVerf
){}
