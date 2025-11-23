package br.sapucaians.controller;

import br.sapucaians.model.Product;
import br.sapucaians.services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService service;

    @PreAuthorize("hasAuthority('admin')")
    @PostMapping("/create")
    public ResponseEntity<?> create(@RequestBody Product product){
        return ResponseEntity.ok(service.create(product));
    }

    @PreAuthorize("hasAuthority('admin')")
    @PostMapping("/create/all")
    public ResponseEntity<?> createAll(@RequestBody List<Product> products){
       List<Product> saved = new ArrayList<>();
       products.forEach(p -> {
           try {
               saved.add(service.create(p));
           } catch (Exception ex){
               System.out.println(ex);
           }
       });

       return ResponseEntity.ok(saved);
    }

    @PreAuthorize("hasAuthority('admin')")
    @PutMapping("/{id}/update")
    public ResponseEntity<?> update(@PathVariable("id") Long id,@RequestBody Product produto){
        return ResponseEntity.ok(service.update(id, produto));
    }

    @PreAuthorize("hasAuthority('admin')")
    @DeleteMapping("/{id}/delete")
    public ResponseEntity<?> delete(@PathVariable("id") Long id){
        service.delete(id);
        return ResponseEntity.ok("");
    }

    @PreAuthorize("hasAuthority('admin')")
    @PostMapping("/{id}/disable")
    public ResponseEntity<?> disable(@PathVariable("id") Long id){
        service.disable(id);
        return ResponseEntity.ok("");
    }

    @GetMapping("/{id}/")
    public ResponseEntity<?> get(@PathVariable("id") Long id){
        return ResponseEntity.ok(service.get(id));
    }

    @GetMapping("/")
    public ResponseEntity<?> getAllNoDisabled(){
        return ResponseEntity.ok(service.getAllNoDisabled());
    }

    @GetMapping("/visibles")
    public ResponseEntity<?> getAllNoDisabledAndVisible(){
        return ResponseEntity.ok(service.getAllNoDisabledAndVisible());
    }


    @GetMapping("/search")
    public ResponseEntity<?> search (
            @RequestParam("s") String s,
            @RequestParam(name = "visible", defaultValue = "true", required = false) boolean visible
    ){
        return ResponseEntity.ok(service.search(s, visible));
    }

    //@PreAuthorize("hasAuthority('role_admin')")
    @PostMapping("/file")
    public ResponseEntity<?> upload( @RequestParam("file") MultipartFile file){
        return ResponseEntity.ok(service.upload(file));
    }

    @GetMapping("/files")
    public ResponseEntity<?> listFiles() {
        return ResponseEntity.ok(service.listFiles());
    }

    @GetMapping("/{id}/download")
    public ResponseEntity<?> download(@PathVariable("id") Long id) {
        var resource = service.download(id);
        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + resource.getFilename() + "\"");
        return ResponseEntity.ok().headers(headers).body(resource);
    }
}
