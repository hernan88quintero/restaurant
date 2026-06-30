package com.restaurant.operations.dto;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
public final class OperationDtos {
 private OperationDtos(){}
 public record TableView(Long id,Integer number,Integer capacity,String sector,String status,Long activeOrderId){}
 public record CreateTable(@NotNull @Positive Integer number,@NotNull @Min(1) Integer capacity,@NotBlank String sector){}
 public record MenuView(Long id,String name,String description,String category,BigDecimal price,String imageUrl,boolean available){}
 public record IngredientInput(@NotNull Long inventoryItemId,@NotNull @DecimalMin("0.001") BigDecimal quantity){}
 public record MenuInput(@NotBlank String name,String description,@NotBlank String category,@NotNull @Positive BigDecimal price,
                         String imageUrl,boolean available,List<IngredientInput> ingredients){}
 public record InventoryView(Long id,String sku,String name,String unit,BigDecimal currentStock,BigDecimal minimumStock,
                             BigDecimal purchasePrice,LocalDate expirationDate,boolean active){}
 public record InventoryInput(@NotBlank String sku,@NotBlank String name,@NotBlank String unit,
                              @NotNull @PositiveOrZero BigDecimal currentStock,@NotNull @PositiveOrZero BigDecimal minimumStock,
                              @NotNull @PositiveOrZero BigDecimal purchasePrice,LocalDate expirationDate){}
 public record CreateOrder(@NotNull Long tableId){}
 public record AddOrderItem(@NotNull Long menuItemId,@NotNull @Min(1) Integer quantity,@Size(max=300) String notes){}
 public record UpdateOrderItem(@NotNull @Min(1) Integer quantity,@Size(max=300) String notes){}
 public record OrderLine(Long id,Long menuItemId,String name,Integer quantity,BigDecimal unitPrice,BigDecimal subtotal,String notes){}
 public record OrderView(Long id,Long tableId,Integer tableNumber,String employee,String status,Instant openedAt,List<OrderLine> items,BigDecimal subtotal){}
 public record InvoiceRequest(@NotBlank String paymentMethod){}
 public record InvoiceLine(String product,Integer quantity,BigDecimal unitPrice,BigDecimal subtotal){}
 public record InvoiceView(Long id,String number,Instant issuedAt,Integer tableNumber,String employee,String paymentMethod,
                           BigDecimal subtotal,BigDecimal tip,BigDecimal total,List<InvoiceLine> items){}
}
