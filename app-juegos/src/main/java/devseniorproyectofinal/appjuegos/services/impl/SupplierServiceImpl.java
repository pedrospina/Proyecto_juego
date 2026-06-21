package devseniorproyectofinal.appjuegos.services.impl;

import org.springframework.stereotype.Service;

import devseniorproyectofinal.appjuegos.mapper.SupplierMapper;
import devseniorproyectofinal.appjuegos.model.DTOs.request.SupplierRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.SupplierResponseDTO;
import devseniorproyectofinal.appjuegos.repository.SupplierRepository;
import devseniorproyectofinal.appjuegos.services.SupplierService;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class SupplierServiceImpl implements SupplierService{

    private final SupplierRepository supplierRepository;
    private final SupplierMapper supplierMapper;

    @Override
    public SupplierResponseDTO registerSupplier(SupplierRequestDTO supplierRequestDTO) {
        
        var supplierEntity = supplierMapper.toEntity(supplierRequestDTO);

        var supplierResponse = supplierMapper.toResponse(supplierRepository.save(supplierEntity));

        return supplierResponse;
    }
    
}
