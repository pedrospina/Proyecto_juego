package devseniorproyectofinal.appjuegos.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import devseniorproyectofinal.appjuegos.model.DTOs.request.SupplierRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.SupplierResponseDTO;
import devseniorproyectofinal.appjuegos.services.SupplierService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/supplier")
public class SupplierController {
    
    // Inyeccion del servicio de suppliers
    private final SupplierService supplierService;

    // Metodo para la creacion de un Supplier(Proveedor)
    @PostMapping("/register")
    public ResponseEntity<SupplierResponseDTO> supplierCreate(@Valid @RequestBody SupplierRequestDTO supplierRequestDTO){
        return ResponseEntity.ok(supplierService.registerSupplier(supplierRequestDTO));
    }

}
