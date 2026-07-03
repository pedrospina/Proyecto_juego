package devseniorproyectofinal.appjuegos.model.DTOs.request;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record ProductRequestDTO(

    @NotBlank(message = "Name product es obligatorio")
    @Pattern(regexp = "^[a-zA-Z1-9 ]{2,50}$")
    String nameProduct,

    @NotNull(message = "Type product es obligatorio")
    @Min(value = 1, message = "El ID del tipo de producto debe ser un número positivo válido")
    Long idTypeProduct,

    @NotBlank(message = "La descripción del producto es obligatoria")
    @Pattern(regexp = "^[a-zA-Z1-9 ]{2,100}$")
    String description,

    @NotNull(message = "El precio del producto es obligatorio")
    @DecimalMin(value = "0.0", inclusive = false, message = "El precio debe ser mayor que cero")
    @Digits(integer = 8, fraction = 2, message = "El precio tiene un formato incorrecto (máximo 8 enteros y 2 decimales)")
    BigDecimal price,

    @NotNull(message = "El Stock del producto es obligatorio")
    @Min(value = 1, message = "El Stock del producto debe ser un número positivo válido")
    int stock

) {}