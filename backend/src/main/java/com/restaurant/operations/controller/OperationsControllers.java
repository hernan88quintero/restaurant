package com.restaurant.operations.controller;
import com.restaurant.audit.domain.AuditLog;
import com.restaurant.audit.repository.AuditLogRepository;
import com.restaurant.operations.dto.OperationDtos.*;
import com.restaurant.operations.service.RestaurantOperationsService;
import com.restaurant.sales.domain.Sale;
import com.restaurant.sales.repository.SaleRepository;
import com.restaurant.auth.repository.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.time.*;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class OperationsControllers { private OperationsControllers(){} }

@RestController @RequestMapping("/api/tables") @RequiredArgsConstructor
class TableController {
 private final RestaurantOperationsService service;
 @GetMapping List<TableView> all(){return service.tables();}
 @PostMapping @PreAuthorize("hasAuthority('TABLES_WRITE')") ResponseEntity<TableView> create(@Valid @RequestBody CreateTable r){return ResponseEntity.status(201).body(service.createTable(r));}
 @PutMapping("/{id}") @PreAuthorize("hasAuthority('TABLES_WRITE')") TableView update(@PathVariable Long id,@Valid @RequestBody CreateTable r){return service.updateTable(id,r);}
 @DeleteMapping("/{id}") @PreAuthorize("hasAuthority('TABLES_WRITE')") ResponseEntity<Void> delete(@PathVariable Long id){service.deleteTable(id);return ResponseEntity.noContent().build();}
 @PatchMapping("/{id}/status") @PreAuthorize("hasAuthority('TABLES_WRITE')") ResponseEntity<Void> status(@PathVariable Long id,@RequestParam String value){service.setTableStatus(id,value);return ResponseEntity.noContent().build();}
}
@RestController @RequestMapping("/api/menu/items") @RequiredArgsConstructor
class MenuController {
 private final RestaurantOperationsService service;
 @GetMapping List<MenuView> all(){return service.menu();}
 @PostMapping @PreAuthorize("hasAuthority('MENU_WRITE')") ResponseEntity<MenuView> create(@Valid @RequestBody MenuInput r){return ResponseEntity.status(201).body(service.createMenu(r));}
 @PutMapping("/{id}") @PreAuthorize("hasAuthority('MENU_WRITE')") MenuView update(@PathVariable Long id,@Valid @RequestBody MenuInput r){return service.updateMenu(id,r);}
 @DeleteMapping("/{id}") @PreAuthorize("hasAuthority('MENU_WRITE')") ResponseEntity<Void> delete(@PathVariable Long id){service.deleteMenu(id);return ResponseEntity.noContent().build();}
}
@RestController @RequestMapping("/api/inventory") @RequiredArgsConstructor
class InventoryController {
 private final RestaurantOperationsService service;
 @GetMapping("/items") List<InventoryView> all(){return service.inventory();}
 @PostMapping("/items") @PreAuthorize("hasAuthority('INVENTORY_WRITE')") ResponseEntity<InventoryView> create(@Valid @RequestBody InventoryInput r){return ResponseEntity.status(201).body(service.createInventory(r));}
 @PutMapping("/items/{id}") @PreAuthorize("hasAuthority('INVENTORY_WRITE')") InventoryView update(@PathVariable Long id,@Valid @RequestBody InventoryInput r){return service.updateInventory(id,r);}
 @DeleteMapping("/items/{id}") @PreAuthorize("hasAuthority('INVENTORY_WRITE')") ResponseEntity<Void> delete(@PathVariable Long id){service.deleteInventory(id);return ResponseEntity.noContent().build();}
 @GetMapping("/low-stock") List<InventoryView> low(){return service.lowStock();}
 @GetMapping("/expiring") List<InventoryView> expiring(@RequestParam(defaultValue="30") int days){return service.expiring(days);}
}
@RestController @RequestMapping("/api/orders") @RequiredArgsConstructor
class OrderController {
 private final RestaurantOperationsService service;
 @PostMapping ResponseEntity<OrderView> create(@Valid @RequestBody CreateOrder r,Principal p){return ResponseEntity.status(201).body(service.openOrder(r,p));}
 @GetMapping("/{id}") OrderView one(@PathVariable Long id){return service.order(id);}
 @PostMapping("/{id}/items") OrderView add(@PathVariable Long id,@Valid @RequestBody AddOrderItem r){return service.addItem(id,r);}
 @PutMapping("/{id}/items/{itemId}") OrderView update(@PathVariable Long id,@PathVariable Long itemId,@Valid @RequestBody UpdateOrderItem r){return service.updateItem(id,itemId,r);}
 @DeleteMapping("/{id}/items/{itemId}") OrderView delete(@PathVariable Long id,@PathVariable Long itemId){return service.removeItem(id,itemId);}
 @PostMapping("/{id}/invoice") InvoiceView invoice(@PathVariable Long id,@Valid @RequestBody InvoiceRequest r){return service.invoice(id,r);}
 @PostMapping("/{id}/cancel") ResponseEntity<Void> cancel(@PathVariable Long id){service.cancel(id);return ResponseEntity.noContent().build();}
}
@RestController @RequestMapping("/api/invoices") @RequiredArgsConstructor
class InvoiceController {
 private final RestaurantOperationsService service;
 @GetMapping("/{id}") InvoiceView one(@PathVariable Long id){return service.getInvoice(id);}
}
@RestController @RequestMapping("/api/sales") @RequiredArgsConstructor
class SalesController {
 private final SaleRepository repo;
 @GetMapping("/report") List<Map<String,Object>> report(@RequestParam @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate from,
   @RequestParam @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate to){return repo.findBySoldAtBetweenOrderBySoldAtDesc(from.atStartOfDay(ZoneOffset.UTC).toInstant(),to.plusDays(1).atStartOfDay(ZoneOffset.UTC).toInstant()).stream().map(s->Map.<String,Object>of("id",s.getId(),"date",s.getSoldAt(),"invoice",s.getInvoice().getInvoiceNumber(),"paymentMethod",s.getPaymentMethod(),"total",s.getTotal())).toList();}
}
@RestController @RequestMapping("/api/audit-logs") @RequiredArgsConstructor
class AuditController {
 private final AuditLogRepository repo;
 @GetMapping @PreAuthorize("hasAuthority('AUDIT_READ')") Page<AuditLog> all(@RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="50") int size){return repo.findAll(PageRequest.of(page,Math.min(size,100),Sort.by("createdAt").descending()));}
}
@RestController @RequestMapping("/api/users") @RequiredArgsConstructor
class UserAdminController {
 private final UserRepository users; private final RoleRepository roles; private final PermissionRepository permissions;
 @GetMapping List<Map<String,Object>> users(){return users.findAll().stream().filter(u->!u.isDeleted()).map(u->Map.<String,Object>of("id",u.getId(),"fullName",u.getFullName(),"email",u.getEmail(),"active",u.isActive(),"roles",u.getRoles().stream().map(r->r.getName()).toList())).toList();}
 @GetMapping("/roles") List<Map<String,Object>> roles(){return roles.findAll().stream().map(r->Map.<String,Object>of("id",r.getId(),"name",r.getName(),"permissions",r.getPermissions().stream().map(p->p.getCode()).toList())).toList();}
 @GetMapping("/permissions") List<Map<String,Object>> permissions(){return permissions.findAll().stream().map(p->Map.<String,Object>of("id",p.getId(),"code",p.getCode(),"name",p.getName())).toList();}
}
