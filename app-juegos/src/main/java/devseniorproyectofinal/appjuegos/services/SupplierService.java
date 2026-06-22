package devseniorproyectofinal.appjuegos.services;

import java.util.List;

import devseniorproyectofinal.appjuegos.model.Nit;
import devseniorproyectofinal.appjuegos.model.DTOs.request.SupplierRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.SupplierResponseDTO;

public interface SupplierService {

    // Metodo para registrar un nuevo proveedor
    SupplierResponseDTO create(SupplierRequestDTO supplierRequestDTO);

    // Metodo para obtener un proveedor por su ID
    SupplierResponseDTO getSupplierById(Long id);

    // Metodo para obtener un proveedor por su nit
    SupplierResponseDTO getSupplierByNit(Nit nit);

    // Metodo para obtener un proveedor por su empresa
    SupplierResponseDTO getSupplierByCompany(String company);

    // Metodo para obtener un proveedor por su contacto
    List<SupplierResponseDTO> getSupplierByContact(String contact);

    // Metodo para obtener un proveedor por su telefono de contacto
    SupplierResponseDTO getSupplierByPhoneContact(String phoneContact);

    // Metodo para obtener todos los proveedores
    List<SupplierResponseDTO> getAllSuppliers();

    // Metodo para actualizar un proveedor
    SupplierResponseDTO update(Long id, SupplierRequestDTO supplierRequestDTO); 
    
    // Metodo para eliminar un proveedor
    void delete(Long id);
}
