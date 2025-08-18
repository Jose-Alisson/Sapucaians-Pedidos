package br.sapucaians.controller;

import br.sapucaians.model.Order;
import br.sapucaians.services.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/orders")
@CrossOrigin("*")
public class PedidoController {

    @Autowired
    private OrderService service;

    @PostMapping("/create")
    public ResponseEntity<?> create (@RequestBody Order pedido){
        System.out.println(pedido);
        return ResponseEntity.ok(service.create(pedido));
    }

    @PutMapping("/{id}/update")
    public ResponseEntity<?> update (@PathVariable("id") Long id, @RequestBody Order dto){
        System.out.println(dto);
        return  ResponseEntity.ok(service.update(id, dto));
    }

    @GetMapping("/{id}/")
    public ResponseEntity<?> getById(@PathVariable("id") Long id){
        return ResponseEntity.ok(service.get(id));
    }

    @GetMapping("/")
    public ResponseEntity<?> getAll(){
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/dates")
    public ResponseEntity<?> getDatesByEstablishment(){
        return  ResponseEntity.ok(service.getDates());
    }
    
    @GetMapping("/byDate")
    public ResponseEntity<?> getAllByDate(@RequestParam("date") String date){
        return ResponseEntity.ok(service.getAllByDate(date));
    }

    @GetMapping("/byIds")
    public ResponseEntity<?> getAllByIds(@RequestParam("id") String id){

        if(id != null && !id.isEmpty()) {
            List<Long> ids = Arrays.stream(id.split(",")).map(Long::parseLong).collect(Collectors.toList());
            return ResponseEntity.ok(service.getAllByIdIn(ids));
        }
        return ResponseEntity.ok("[]");
    }
}
