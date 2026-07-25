package devseniorproyectofinal.appjuegos.services.impl;
import java.util.List;

import devseniorproyectofinal.appjuegos.model.DTOs.request.OrderRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.OrderResponseDTO;

public interface OrderService {
    
    // Metodo de Create
    OrderResponseDTO create_order(OrderRequestDTO orderResquest);

    // Metodo de Read for Id
    OrderResponseDTO readById_order(Long id);

    // Metodo de Read All
    List<OrderResponseDTO> readAll_order();

    OrderResponseDTO update_order(Long id, OrderRequestDTO orderRequestDTO);

    void delete_order(Long id);

}

