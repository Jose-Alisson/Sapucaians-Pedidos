package br.sapucaians.controller;

import br.sapucaians.dto.OrderDetailDTO;
import br.sapucaians.model.Order;
import br.sapucaians.services.OrderService;
import br.sapucaians.services.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/orders")
public class OrdersController {

    @Autowired
    private OrderService service;

    @PostMapping("/create")
    public ResponseEntity<OrderDetailDTO> create (@RequestBody Order order){
        return ResponseEntity.ok(service.create(order));
    }

    @PutMapping("/{id}/update")
    public ResponseEntity<OrderDetailDTO> update (@PathVariable("id") Long id, @RequestBody Order dto){
        return ResponseEntity.ok(service.update(id, dto));
    }

    @GetMapping("/{id}/")
    public ResponseEntity<OrderDetailDTO> getById(@PathVariable("id") Long id){
        return ResponseEntity.ok(service.get(id));
    }

    @GetMapping("/")
    public ResponseEntity<List<OrderDetailDTO>> getAll(){
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/dates")
    public ResponseEntity<?> getDates(){
        return  ResponseEntity.ok(service.getDates());
    }
    
    @GetMapping("/byDate")
    public ResponseEntity<List<OrderDetailDTO>> getAllByDate(@RequestParam("date") String date){
        return ResponseEntity.ok(service.getAllByDate(date));
    }

    @GetMapping("/byIds")
    public ResponseEntity<?> getAllByIds(@RequestParam("ids") String id){
        if(id != null && !id.isEmpty()) {
            List<Long> ids = Arrays.stream(id.split(",")).map(Long::parseLong).collect(Collectors.toList());
            return ResponseEntity.ok(service.getAllByIdIn(ids));
        }
        return ResponseEntity.ok("[]");
    }
}
