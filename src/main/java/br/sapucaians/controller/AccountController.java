package br.sapucaians.controller;

import br.sapucaians.model.Account;
import br.sapucaians.services.AccountService;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/accounts")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class AccountController {

    @Autowired
    private AccountService service;

    @PostMapping("/create")
    public ResponseEntity<?> create(@RequestBody Account account){
        return ResponseEntity.ok(service.create(account));
    }

    @PutMapping("/update")
    public ResponseEntity<?> updateME(@RequestBody Account account){
        return ResponseEntity.ok(service.updateMe(account));
    }

    @PreAuthorize("hasAuthority('role_admin')")
    @PutMapping("/{id}/update")
    public ResponseEntity<?> update(@PathVariable("id") Long id, @RequestBody Account account){
        return ResponseEntity.ok(service.update(id, account));
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(
            @RequestParam("user") String user,
            @RequestParam("password") String password,
            @RequestParam(value = "isExpiry", required = false, defaultValue = "true") boolean isExpiry) {

        return ResponseEntity.ok(service.login(user, password, isExpiry));
    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteMe(){
        service.deleteMe();
        return ResponseEntity.ok("");
    }

    @PreAuthorize("hasAuthority('role_admin')")
    @DeleteMapping("/{id}/delete")
    public ResponseEntity<?> delete(@PathVariable("id") Long id){
        service.delete(id);
        return ResponseEntity.ok("");
    }

    @GetMapping("/me")
    public ResponseEntity<?> getMe(){
        return ResponseEntity.ok(service.getMe());
    }
}
