package devseniorproyectofinal.appjuegos.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import devseniorproyectofinal.appjuegos.model.DTOs.request.OrderDetailsRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.OrderDetailsResponseDTO;
import devseniorproyectofinal.appjuegos.services.impl.OrderDetailsService;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/ordersdetails")
public class OrderDetailsController {
    

     // Inyeccion del servicio de Order
     private final OrderDetailsService orderdetailsService;

     // Metodo para la creacion del orden C -> Create
     @PostMapping("/register")
     public ResponseEntity<OrderDetailsResponseDTO> orderCreateDetails(@RequestBody OrderDetailsRequestDTO orderRequestDTO){
         return ResponseEntity.ok(orderdetailsService.create_order_details(orderRequestDTO));
     }
 
     // Metodo para la lectura de datos del Order R -> Read for ID
     @GetMapping("view/{id}")
     public ResponseEntity<OrderDetailsResponseDTO> orderReadById(@PathVariable Long id){
         return ResponseEntity.ok(orderdetailsService.readById_order_details(id));
     }
 
     // Metodo para la lectura de datos del Order  ----> ReadAll
     @GetMapping("/view/orders")
     public List<OrderDetailsResponseDTO> order_ReadAll(){
         return orderdetailsService.readAll_order_details();
     }
 
     // Metodo para la actualizar datos de Order ----> Update
 
     @PutMapping("/update/{id}")
     public ResponseEntity<OrderDetailsResponseDTO> userUpdate(@PathVariable Long id, @RequestBody OrderDetailsRequestDTO orderdetailsRequestDTO){
         return ResponseEntity.ok(orderdetailsService.update_order_details(id, orderdetailsRequestDTO));
     }
 
     // Metodo para eliminar datos de Order  ----> Delete
 
     @DeleteMapping("/delete/{id}")
     public ResponseEntity<Void> orderDelete(@PathVariable Long id){
         orderdetailsService.delete_order_details(id);
         return ResponseEntity.noContent().build();
     }
}
