package br.sapucaians.controller;

import br.sapucaians.dto.LocalitySummaryDTO;
import br.sapucaians.model.Locality;
import br.sapucaians.services.LocalityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/locality")
public class LocalityController {

    @Autowired
    private LocalityService service;

    @PreAuthorize("hasAuthority('role_admin')")
    @PostMapping("/create")
    public ResponseEntity<?> create(@RequestBody Locality localidade){
        return ResponseEntity.ok(service.create(localidade));
    }

    @PreAuthorize("hasAuthority('role_admin')")
    @PutMapping("/{id}/update")
    public ResponseEntity<?> update(@PathVariable("id") Long id, @RequestBody LocalitySummaryDTO localidade){
        return ResponseEntity.ok(service.update(id, localidade));
    }

    @PreAuthorize("hasAuthority('role_admin')")
    @DeleteMapping("/{id}/delete")
    public ResponseEntity<?> delete(@PathVariable("id") Long id){
        service.delete(id);
        return ResponseEntity.ok().body(null);
    }

    @GetMapping("/{id}/")
    public ResponseEntity<?> getById(@PathVariable("id") Long id){
        return ResponseEntity.ok(service.getById(id));
    }

    @GetMapping("/byName")
    public ResponseEntity<?> getByName(@RequestParam("name") String name){
        return ResponseEntity.ok(service.findByName(name));
    }

    @GetMapping("/")
    public ResponseEntity<?> getAll(){
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/detail")
    public ResponseEntity<?> getAllDetail(){
        return ResponseEntity.ok(service.getAllDetail());
    }

}
