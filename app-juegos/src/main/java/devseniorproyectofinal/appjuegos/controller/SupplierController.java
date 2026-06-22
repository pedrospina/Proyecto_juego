package devseniorproyectofinal.appjuegos.controller;

import java.util.List;

import org.hibernate.Remove;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import devseniorproyectofinal.appjuegos.model.Nit;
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
    public ResponseEntity<SupplierResponseDTO> supplierCreate(@Valid @RequestBody SupplierRequestDTO supplierRequestDTO) {

        return ResponseEntity.ok(supplierService.create(supplierRequestDTO));

    }

    // Metodo para buscar por ID
    @GetMapping("id/{id}")
    public ResponseEntity<SupplierResponseDTO> readSupplierById(@PathVariable Long id) {

        return ResponseEntity.ok(supplierService.getSupplierById(id));

    }

    // Metodo para buscar por Nit
    @GetMapping("/nit")
    public ResponseEntity<SupplierResponseDTO> readSupplierByNit(@RequestBody Nit nit) {

        return ResponseEntity.ok(supplierService.getSupplierByNit(nit));

    }

    // Metodo para buscar por empresa
    @GetMapping("/company/{company}")
    public ResponseEntity<SupplierResponseDTO> readSupplierByCompany(@PathVariable String company) {

        return ResponseEntity.ok(supplierService.getSupplierByCompany(company));

    }

    // Metodo para buscar por contacto    
    @GetMapping("/contact/{contact}")
    public ResponseEntity<List<SupplierResponseDTO>> readSupplierByContact(@PathVariable String contact) {

        return ResponseEntity.ok(supplierService.getSupplierByContact(contact));

    }

    // Metodo para buscar por numero de contacto
    @GetMapping("/phoneContact/{phoneContact}")
    public ResponseEntity<SupplierResponseDTO> readSupplierByPhoneContact(@PathVariable String phoneContact) {

        return ResponseEntity.ok(supplierService.getSupplierByPhoneContact(phoneContact));

    }

    // Metodo para obtener todos los proveedores
    @GetMapping("/all")
    public ResponseEntity<List<SupplierResponseDTO>> readAllSuppliers() {

        return ResponseEntity.ok(supplierService.getAllSuppliers());

    }

    // Metodo para actualizar un proveedor
    @PutMapping("/update/{id}")
    public ResponseEntity<SupplierResponseDTO> updateSupplier(@Valid @RequestBody SupplierRequestDTO supplierRequestDTO, @PathVariable Long id) {
        
        return ResponseEntity.ok(supplierService.update(id, supplierRequestDTO));
    
    }

    // Metodo para eliminar un proveedor
    @DeleteMapping("/delete/{id}")
    public void deleteSupplier(@PathVariable Long id) {
        
        supplierService.delete(id);
    
    }

}
