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

import devseniorproyectofinal.appjuegos.model.DTOs.request.OrderRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.OrderResponseDTO;
import devseniorproyectofinal.appjuegos.services.impl.OrderService;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/orders")
public class OrderController {
    

     // Inyeccion del servicio de Order
     private final OrderService orderService;

     // Metodo para la creacion del orden C -> Create
     @PostMapping("/register")
     public ResponseEntity<OrderResponseDTO> orderCreate(@RequestBody OrderRequestDTO orderRequestDTO){
         return ResponseEntity.ok(orderService.create_order(orderRequestDTO));
     }
 
     // Metodo para la lectura de datos del Order R -> Read for ID
     @GetMapping("view/{id}")
     public ResponseEntity<OrderResponseDTO> orderReadById(@PathVariable Long id){
         return ResponseEntity.ok(orderService.readById_order(id));
     }
 
     // Metodo para la lectura de datos del Order  ----> ReadAll
     @GetMapping("/view/orders")
     public List<OrderResponseDTO> orderReadAll(){
         return orderService.readAll_order();
     }
 
     // Metodo para la actualizar datos de Order ----> Update
 
     @PutMapping("/update/{id}")
     public ResponseEntity<OrderResponseDTO> orderUpdate(@PathVariable Long id, @RequestBody OrderRequestDTO orderRequestDTO){
         return ResponseEntity.ok(orderService.update_order(id, orderRequestDTO));
     }
 
     // Metodo para eliminar datos de Order  ----> Delete
 
     @DeleteMapping("/delete/{id}")
     public ResponseEntity<Void> orderDelete(@PathVariable Long id){
         orderService.delete_order(id);
         return ResponseEntity.noContent().build();
     }
}
