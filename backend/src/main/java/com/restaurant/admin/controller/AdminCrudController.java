package com.restaurant.admin.controller;
import com.restaurant.admin.dto.AdminDtos.*;
import com.restaurant.admin.service.AdminCrudService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;
public final class AdminCrudController {private AdminCrudController(){}}
@RestController @RequestMapping("/api/employees") @RequiredArgsConstructor
class EmployeeController{
 private final AdminCrudService service;
 @GetMapping List<EmployeeView> all(){return service.employees();}
 @PostMapping ResponseEntity<EmployeeView> create(@Valid @RequestBody EmployeeInput r){return ResponseEntity.status(201).body(service.saveEmployee(null,r));}
 @PutMapping("/{id}") EmployeeView update(@PathVariable Long id,@Valid @RequestBody EmployeeInput r){return service.saveEmployee(id,r);}
 @DeleteMapping("/{id}") ResponseEntity<Void> delete(@PathVariable Long id){service.deleteEmployee(id);return ResponseEntity.noContent().build();}
}
@RestController @RequestMapping("/api/suppliers") @RequiredArgsConstructor
class SupplierController{
 private final AdminCrudService service;
 @GetMapping List<SupplierView> all(){return service.suppliers();}
 @PostMapping ResponseEntity<SupplierView> create(@Valid @RequestBody SupplierInput r){return ResponseEntity.status(201).body(service.saveSupplier(null,r));}
 @PutMapping("/{id}") SupplierView update(@PathVariable Long id,@Valid @RequestBody SupplierInput r){return service.saveSupplier(id,r);}
 @DeleteMapping("/{id}") ResponseEntity<Void> delete(@PathVariable Long id){service.deleteSupplier(id);return ResponseEntity.noContent().build();}
}
