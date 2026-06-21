package devseniorproyectofinal.appjuegos.services;

import devseniorproyectofinal.appjuegos.model.DTOs.request.SupplierRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.SupplierResponseDTO;

public interface SupplierService {

    SupplierResponseDTO registerSupplier(SupplierRequestDTO supplierRequestDTO);
    
}
