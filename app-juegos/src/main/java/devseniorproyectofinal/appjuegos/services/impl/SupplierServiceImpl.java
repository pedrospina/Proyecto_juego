package devseniorproyectofinal.appjuegos.services.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import devseniorproyectofinal.appjuegos.exceptions.ConflictException;
import devseniorproyectofinal.appjuegos.mapper.SupplierMapper;
import devseniorproyectofinal.appjuegos.model.Nit;
import devseniorproyectofinal.appjuegos.model.DTOs.request.SupplierRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.SupplierResponseDTO;
import devseniorproyectofinal.appjuegos.repository.SupplierRepository;
import devseniorproyectofinal.appjuegos.services.SupplierService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class SupplierServiceImpl implements SupplierService {

    private final SupplierRepository supplierRepository;
    private final SupplierMapper supplierMapper;

    // Metodo para registrar un nuevo proveedor
    @Override
    @Transactional
    public SupplierResponseDTO create(SupplierRequestDTO supplierRequestDTO) {

        if (supplierRepository.existsByNit(supplierRequestDTO.nit()+"-"+supplierRequestDTO.numberVerf())) {
            throw new ConflictException("Erro!! El nit ya existe en la base de datos, no se puede repetir");
        }

        var supplierEntity = supplierMapper.toEntity(supplierRequestDTO);

        var supplierResponse = supplierMapper.toResponse(supplierRepository.save(supplierEntity));

        return supplierResponse;
    }

    // Metodo para obtener un proveedor por su ID
    @Override
    @Transactional
    public SupplierResponseDTO getSupplierById(Long id) {

        var supplierEntity = supplierRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Proveedor no encontrado con id: " + id));

        var supplierResponse = supplierMapper.toResponse(supplierEntity);

        return supplierResponse;
    }

    // Metodo para obtener un proveedor por su nit
    @Override
    @Transactional
    public SupplierResponseDTO getSupplierByNit(Nit nitDiv) {

        String nit = nitDiv.nit() +"-"+ nitDiv.digitoVerf();

        var supplierEntity = supplierRepository.findByNit(nit)
                .orElseThrow(() -> new RuntimeException("Proveedor no encontrado con nit " + nit));

        var supplierResponse = supplierMapper.toResponse(supplierEntity);

        return supplierResponse;
    }

    // Metodo para obtener un proveedor por su empresa
    @Override
    @Transactional
    public SupplierResponseDTO getSupplierByCompany(String company) {

        var supplierEntity = supplierRepository.findByCompany(company)
                .orElseThrow(() -> new RuntimeException("Proveedor no encontrado con empresa " + company));

        var supplierResponse = supplierMapper.toResponse(supplierEntity);

        return supplierResponse;
    }

    // Metodo para obtener un proveedor por su contacto
    @Override
    @Transactional
    public List<SupplierResponseDTO> getSupplierByContact(String contact) {

        var supplierEntity = supplierRepository.findByContactContaining(contact);

        var supplierResponse = supplierEntity.stream()
                .map(supplierMapper::toResponse)
                .toList();

        return supplierResponse;
    }

    // Metodo para obtener un proveedor por numero de contacto
    @Override
    @Transactional
    public SupplierResponseDTO getSupplierByPhoneContact(String phoneContact) {

        var supplierEntity = supplierRepository.findByPhoneContact(phoneContact)
                .orElseThrow(() -> new RuntimeException("Proveedor no encontrado con numero " + phoneContact));

        var supplierResponse = supplierMapper.toResponse(supplierEntity);

        return supplierResponse;

    }

    // Metodo para obtener todos los proveedores
    @Override
    @Transactional
    public List<SupplierResponseDTO> getAllSuppliers() {

        var listSuppliersResponse = supplierRepository.findAll().stream()
                .map(supplierMapper::toResponse)
                .toList();

        return listSuppliersResponse;
    }

    // Metodo para actualizar info del Supplier
    @Override
    @Transactional
    public SupplierResponseDTO update(Long id, SupplierRequestDTO request){

        var entityUpdate = supplierRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("El id no coincide o no existe el proveedor"));

        entityUpdate.setNit(request.nit()+"-"+request.numberVerf());
        entityUpdate.setCompany(request.company());
        entityUpdate.setContact(request.contact());
        entityUpdate.setPhoneContact(request.phoneContact());

        var entityResponse = supplierMapper.toResponse(entityUpdate);

        return entityResponse;

    }

    @Override
    @Transactional
    public void delete(Long id){
        supplierRepository.deleteById(id);
    }

}
