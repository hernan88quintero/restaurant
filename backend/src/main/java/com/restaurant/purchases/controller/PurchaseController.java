package com.restaurant.purchases.controller;
import com.restaurant.purchases.dto.PurchaseDtos.*;import com.restaurant.purchases.service.PurchaseService;import jakarta.validation.Valid;import lombok.RequiredArgsConstructor;import org.springframework.http.*;import org.springframework.web.bind.annotation.*;import java.security.Principal;import java.util.List;
@RestController @RequestMapping("/api/purchases") @RequiredArgsConstructor
public class PurchaseController{
 private final PurchaseService service;
 @GetMapping List<View> all(){return service.all();}
 @PostMapping ResponseEntity<View> create(@Valid @RequestBody Input r,Principal p){return ResponseEntity.status(201).body(service.create(r,p));}
 @PostMapping("/{id}/confirm") View confirm(@PathVariable Long id){return service.confirm(id);}
}
