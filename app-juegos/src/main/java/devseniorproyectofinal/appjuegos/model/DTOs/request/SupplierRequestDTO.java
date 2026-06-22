package devseniorproyectofinal.appjuegos.model.DTOs.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record SupplierRequestDTO(

    @NotBlank(message = "Nit es obligatorio")
    @Pattern(regexp = "^[0-9]{9}$", message = "Nit debe contener 9 digitos")
    String nit,

    @NotBlank(message = "El numero de verificacion es obligatorio")
    @Pattern(regexp = "^[0-9]$", message = "Nverf debe contener 1 digitos")
    String numberVerf,

    @NotBlank(message = "Company es obligatorio")
    @Pattern(regexp = "^[a-zA-Z0-9 ]{2,50}$", message = "Company debe contener entre 2 y 50 caracteres alfanumericos")
    String company,

    @NotBlank(message = "Contact es obligatorio")
    @Pattern(regexp = "^[a-zA-Z ]{2,50}$", message = "Contact debe contener entre 2 y 50 caracteres alfabeticos")
    String contact,

    @NotBlank(message = "Phone contact es obligatorio")
    @Pattern(regexp = "^[0-9]{10}$", message = "Phone contact debe contener 10 digitos")
    String phoneContact
){}