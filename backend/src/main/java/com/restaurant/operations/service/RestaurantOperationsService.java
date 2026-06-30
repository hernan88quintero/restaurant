package com.restaurant.operations.service;
import com.restaurant.audit.service.AuditService;
import com.restaurant.auth.repository.UserRepository;
import com.restaurant.inventory.domain.*;
import com.restaurant.inventory.repository.*;
import com.restaurant.invoices.domain.*;
import com.restaurant.invoices.repository.InvoiceRepository;
import com.restaurant.menu.domain.*;
import com.restaurant.menu.repository.MenuItemRepository;
import com.restaurant.operations.dto.OperationDtos.*;
import com.restaurant.orders.domain.*;
import com.restaurant.orders.repository.OrderRepository;
import com.restaurant.sales.domain.Sale;
import com.restaurant.sales.repository.SaleRepository;
import com.restaurant.shared.exception.ApiException;
import com.restaurant.tables.domain.RestaurantTable;
import com.restaurant.tables.repository.RestaurantTableRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.*;
import java.security.Principal;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;
@Service @RequiredArgsConstructor
public class RestaurantOperationsService {
 private static final List<Order.Status> ACTIVE=List.of(Order.Status.OPEN,Order.Status.PREPARING,Order.Status.SERVED);
 private final RestaurantTableRepository tables; private final OrderRepository orders; private final MenuItemRepository menu;
 private final InventoryItemRepository inventory; private final StockMovementRepository movements; private final InvoiceRepository invoices;
 private final SaleRepository sales; private final UserRepository users; private final AuditService audit;
 @Transactional(readOnly=true) public List<TableView> tables(){return tables.findByDeletedFalseOrderBySectorAscNumberAsc().stream().map(t->new TableView(t.getId(),t.getNumber(),t.getCapacity(),t.getSector(),t.getStatus().name(),
   orders.findFirstByRestaurantTableIdAndStatusIn(t.getId(),ACTIVE).map(Order::getId).orElse(null))).toList();}
 @Transactional public TableView createTable(CreateTable r){var t=new RestaurantTable();t.setNumber(r.number());t.setCapacity(r.capacity());t.setSector(r.sector());tables.save(t);audit.record("CREATE","restaurant_tables",t.getId(),null);return new TableView(t.getId(),t.getNumber(),t.getCapacity(),t.getSector(),t.getStatus().name(),null);}
 @Transactional public TableView updateTable(Long id,CreateTable r){var t=tables.findForUpdate(id).orElseThrow(()->ApiException.notFound("Mesa",id));t.setNumber(r.number());t.setCapacity(r.capacity());t.setSector(r.sector());audit.record("UPDATE","restaurant_tables",id,null);return new TableView(t.getId(),t.getNumber(),t.getCapacity(),t.getSector(),t.getStatus().name(),orders.findFirstByRestaurantTableIdAndStatusIn(id,ACTIVE).map(Order::getId).orElse(null));}
 @Transactional public void deleteTable(Long id){var t=tables.findForUpdate(id).orElseThrow(()->ApiException.notFound("Mesa",id));if(orders.existsByRestaurantTableIdAndStatusIn(id,ACTIVE))throw ApiException.conflict("No se puede eliminar una mesa con pedido activo");t.setDeleted(true);audit.record("DELETE","restaurant_tables",id,null);}
 @Transactional public void setTableStatus(Long id,String value){var t=tables.findForUpdate(id).orElseThrow(()->ApiException.notFound("Mesa",id));var status=RestaurantTable.Status.valueOf(value);
   if(orders.existsByRestaurantTableIdAndStatusIn(id,ACTIVE)&&status!=RestaurantTable.Status.OCCUPIED)throw ApiException.conflict("La mesa tiene un pedido activo");
   t.setStatus(status);audit.record("STATUS","restaurant_tables",id,"{\"status\":\""+status+"\"}");}
 @Transactional(readOnly=true) public List<MenuView> menu(){return menu.findByDeletedFalseOrderByCategoryAscNameAsc().stream().map(this::menuView).toList();}
 @Transactional public MenuView createMenu(MenuInput r){var m=new MenuItem();m.setName(r.name());m.setDescription(r.description());m.setCategory(r.category());m.setPrice(r.price());m.setImageUrl(r.imageUrl());m.setAvailable(r.available());
   if(r.ingredients()!=null)r.ingredients().forEach(x->{var i=new MenuItemIngredient();i.setMenuItem(m);i.setInventoryItem(inventory.findById(x.inventoryItemId()).orElseThrow(()->ApiException.notFound("Insumo",x.inventoryItemId())));i.setQuantity(x.quantity());m.getIngredients().add(i);});
   menu.save(m);audit.record("CREATE","menu_items",m.getId(),null);return menuView(m);}
 @Transactional public MenuView updateMenu(Long id,MenuInput r){var m=menu.findWithIngredientsById(id).orElseThrow(()->ApiException.notFound("Producto de menú",id));m.setName(r.name());m.setDescription(r.description());m.setCategory(r.category());m.setPrice(r.price());m.setImageUrl(r.imageUrl());m.setAvailable(r.available());if(r.ingredients()!=null){m.getIngredients().clear();r.ingredients().forEach(x->{var ing=new MenuItemIngredient();ing.setMenuItem(m);ing.setInventoryItem(inventory.findById(x.inventoryItemId()).orElseThrow(()->ApiException.notFound("Insumo",x.inventoryItemId())));ing.setQuantity(x.quantity());m.getIngredients().add(ing);});}audit.record("UPDATE","menu_items",id,null);return menuView(m);}
 @Transactional public void deleteMenu(Long id){var m=menu.findById(id).orElseThrow(()->ApiException.notFound("Producto de menú",id));m.setDeleted(true);m.setAvailable(false);audit.record("DELETE","menu_items",id,null);}
 @Transactional(readOnly=true) public List<InventoryView> inventory(){return inventory.findByDeletedFalseOrderByName().stream().map(this::inventoryView).toList();}
 @Transactional(readOnly=true) public List<InventoryView> lowStock(){return inventory.lowStock().stream().map(this::inventoryView).toList();}
 @Transactional(readOnly=true) public List<InventoryView> expiring(int days){return inventory.findByDeletedFalseAndExpirationDateBetween(LocalDate.now(),LocalDate.now().plusDays(days)).stream().map(this::inventoryView).toList();}
 @Transactional public InventoryView createInventory(InventoryInput r){var i=new InventoryItem();i.setSku(r.sku());i.setName(r.name());i.setUnit(r.unit());i.setCurrentStock(r.currentStock());i.setMinimumStock(r.minimumStock());i.setPurchasePrice(r.purchasePrice());i.setExpirationDate(r.expirationDate());inventory.save(i);audit.record("CREATE","inventory_items",i.getId(),null);return inventoryView(i);}
 @Transactional public InventoryView updateInventory(Long id,InventoryInput r){var i=inventory.findForUpdate(id).orElseThrow(()->ApiException.notFound("Insumo",id));var previous=i.getCurrentStock();i.setSku(r.sku());i.setName(r.name());i.setUnit(r.unit());i.setCurrentStock(r.currentStock());i.setMinimumStock(r.minimumStock());i.setPurchasePrice(r.purchasePrice());i.setExpirationDate(r.expirationDate());if(previous.compareTo(r.currentStock())!=0){var movement=new StockMovement();movement.setItem(i);movement.setType(r.currentStock().compareTo(previous)>0?StockMovement.Type.ADJUSTMENT_IN:StockMovement.Type.ADJUSTMENT_OUT);movement.setQuantity(r.currentStock().subtract(previous));movement.setPreviousStock(previous);movement.setResultingStock(r.currentStock());movement.setNotes("Ajuste desde ABM");movements.save(movement);}audit.record("UPDATE","inventory_items",id,null);return inventoryView(i);}
 @Transactional public void deleteInventory(Long id){var i=inventory.findForUpdate(id).orElseThrow(()->ApiException.notFound("Insumo",id));i.setDeleted(true);i.setActive(false);audit.record("DELETE","inventory_items",id,null);}
 @Transactional public OrderView openOrder(CreateOrder r,Principal p){var table=tables.findForUpdate(r.tableId()).orElseThrow(()->ApiException.notFound("Mesa",r.tableId()));
   if(table.getStatus()==RestaurantTable.Status.OUT_OF_SERVICE)throw ApiException.conflict("La mesa está fuera de servicio");
   if(orders.existsByRestaurantTableIdAndStatusIn(table.getId(),ACTIVE))throw ApiException.conflict("La mesa ya tiene un pedido activo");
   var o=new Order();o.setRestaurantTable(table);o.setEmployee(users.findByEmailIgnoreCaseAndDeletedFalse(p.getName()).orElseThrow());orders.save(o);table.setStatus(RestaurantTable.Status.OCCUPIED);audit.record("OPEN","orders",o.getId(),null);return orderView(o);}
 @Transactional(readOnly=true) public OrderView order(Long id){return orderView(orders.findDetailedById(id).orElseThrow(()->ApiException.notFound("Pedido",id)));}
 @Transactional public OrderView addItem(Long id,AddOrderItem r){var o=activeOrder(id);var m=menu.findById(r.menuItemId()).filter(x->!x.isDeleted()&&x.isAvailable()).orElseThrow(()->ApiException.notFound("Producto de menú",r.menuItemId()));
   var line=o.getDetails().stream().filter(x->x.getMenuItem().getId().equals(m.getId())&&Objects.equals(x.getNotes(),r.notes())).findFirst().orElse(null);
   if(line==null){line=new OrderDetail();line.setOrder(o);line.setMenuItem(m);line.setUnitPrice(m.getPrice());line.setQuantity(r.quantity());line.setNotes(r.notes());o.getDetails().add(line);}else line.setQuantity(line.getQuantity()+r.quantity());
   orders.save(o);audit.record("ADD_ITEM","orders",id,null);return orderView(o);}
 @Transactional public OrderView updateItem(Long id,Long itemId,UpdateOrderItem r){var o=activeOrder(id);var line=o.getDetails().stream().filter(x->x.getId().equals(itemId)).findFirst().orElseThrow(()->ApiException.notFound("Ítem",itemId));line.setQuantity(r.quantity());line.setNotes(r.notes());return orderView(o);}
 @Transactional public OrderView removeItem(Long id,Long itemId){var o=activeOrder(id);if(!o.getDetails().removeIf(x->x.getId().equals(itemId)))throw ApiException.notFound("Ítem",itemId);return orderView(o);}
 @Transactional public InvoiceView invoice(Long id,InvoiceRequest r){var o=activeOrder(id);if(o.getDetails().isEmpty())throw ApiException.badRequest("No se puede facturar un pedido sin ítems");if(invoices.existsByOrderId(id))throw ApiException.conflict("El pedido ya fue facturado");
   var required=new TreeMap<Long,BigDecimal>();for(var d:o.getDetails()){var m=menu.findWithIngredientsById(d.getMenuItem().getId()).orElseThrow();for(var ing:m.getIngredients())required.merge(ing.getInventoryItem().getId(),ing.getQuantity().multiply(BigDecimal.valueOf(d.getQuantity())),BigDecimal::add);}
   for(var req:required.entrySet()){var item=inventory.findForUpdate(req.getKey()).orElseThrow();if(item.getCurrentStock().compareTo(req.getValue())<0)throw ApiException.conflict("Stock insuficiente de "+item.getName()+": requiere "+req.getValue()+", disponible "+item.getCurrentStock());var previous=item.getCurrentStock();item.setCurrentStock(previous.subtract(req.getValue()));var mov=new StockMovement();mov.setItem(item);mov.setType(StockMovement.Type.SALE);mov.setQuantity(req.getValue().negate());mov.setPreviousStock(previous);mov.setResultingStock(item.getCurrentStock());mov.setReferenceType("ORDER");mov.setReferenceId(id);movements.save(mov);}
   var inv=new Invoice();inv.setInvoiceNumber("FAC-"+LocalDate.now().format(DateTimeFormatter.BASIC_ISO_DATE)+"-"+String.format("%06d",id));inv.setOrder(o);inv.setIssuedAt(Instant.now());inv.setPaymentMethod(r.paymentMethod());var subtotal=orderSubtotal(o);inv.setSubtotal(subtotal);inv.setTip(subtotal.multiply(new BigDecimal("0.10")).setScale(2,RoundingMode.HALF_UP));inv.setTotal(subtotal.add(inv.getTip()));
   for(var d:o.getDetails()){var x=new InvoiceDetail();x.setInvoice(inv);x.setProductName(d.getMenuItem().getName());x.setQuantity(d.getQuantity());x.setUnitPrice(d.getUnitPrice());x.setSubtotal(d.getUnitPrice().multiply(BigDecimal.valueOf(d.getQuantity())));inv.getDetails().add(x);}invoices.save(inv);
   var sale=new Sale();sale.setInvoice(inv);sale.setSoldAt(inv.getIssuedAt());sale.setTotal(inv.getTotal());sale.setPaymentMethod(inv.getPaymentMethod());sales.save(sale);o.setStatus(Order.Status.CLOSED);o.setClosedAt(Instant.now());o.getRestaurantTable().setStatus(RestaurantTable.Status.AVAILABLE);audit.record("INVOICE","invoices",inv.getId(),"{\"orderId\":"+id+"}");return invoiceView(inv);}
 @Transactional public void cancel(Long id){var o=activeOrder(id);o.setStatus(Order.Status.CANCELLED);o.setClosedAt(Instant.now());o.getRestaurantTable().setStatus(RestaurantTable.Status.AVAILABLE);audit.record("CANCEL","orders",id,null);}
 @Transactional(readOnly=true) public InvoiceView getInvoice(Long id){return invoiceView(invoices.findDetailedById(id).orElseThrow(()->ApiException.notFound("Factura",id)));}
 private Order activeOrder(Long id){var o=orders.findForUpdate(id).orElseThrow(()->ApiException.notFound("Pedido",id));if(!ACTIVE.contains(o.getStatus()))throw ApiException.conflict("El pedido no está activo");return o;}
 private BigDecimal orderSubtotal(Order o){return o.getDetails().stream().map(x->x.getUnitPrice().multiply(BigDecimal.valueOf(x.getQuantity()))).reduce(BigDecimal.ZERO,BigDecimal::add);}
 private OrderView orderView(Order o){var lines=o.getDetails().stream().map(x->new OrderLine(x.getId(),x.getMenuItem().getId(),x.getMenuItem().getName(),x.getQuantity(),x.getUnitPrice(),x.getUnitPrice().multiply(BigDecimal.valueOf(x.getQuantity())),x.getNotes())).toList();return new OrderView(o.getId(),o.getRestaurantTable().getId(),o.getRestaurantTable().getNumber(),o.getEmployee().getFullName(),o.getStatus().name(),o.getOpenedAt(),lines,orderSubtotal(o));}
 private InvoiceView invoiceView(Invoice i){return new InvoiceView(i.getId(),i.getInvoiceNumber(),i.getIssuedAt(),i.getOrder().getRestaurantTable().getNumber(),i.getOrder().getEmployee().getFullName(),i.getPaymentMethod(),i.getSubtotal(),i.getTip(),i.getTotal(),i.getDetails().stream().map(x->new InvoiceLine(x.getProductName(),x.getQuantity(),x.getUnitPrice(),x.getSubtotal())).toList());}
 private MenuView menuView(MenuItem m){return new MenuView(m.getId(),m.getName(),m.getDescription(),m.getCategory(),m.getPrice(),m.getImageUrl(),m.isAvailable());}
 private InventoryView inventoryView(InventoryItem i){return new InventoryView(i.getId(),i.getSku(),i.getName(),i.getUnit(),i.getCurrentStock(),i.getMinimumStock(),i.getPurchasePrice(),i.getExpirationDate(),i.isActive());}
}
