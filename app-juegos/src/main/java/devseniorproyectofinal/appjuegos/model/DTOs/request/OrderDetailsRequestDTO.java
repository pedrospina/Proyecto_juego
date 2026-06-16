package devseniorproyectofinal.appjuegos.model.DTOs.request;


import jakarta.validation.constraints.*;
public class OrderDetailsRequestDTO {

    @NotBlank(message = "ID es obligatorio")
    @Pattern(regexp = "^[a-zA-Z0-9@$._!#]{8,15}$")
     String id_product;
  

     @NotNull(message = "Type user es obligatorio")
     Long quamtity;
  
     
    @NotBlank(message = "Number es obligatorio")
    @Pattern(regexp = "^(10000 - 1000000)$")
     Number unit_price;
}
