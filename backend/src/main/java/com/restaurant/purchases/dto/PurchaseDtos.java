package com.restaurant.purchases.dto;
import jakarta.validation.Valid;import jakarta.validation.constraints.*;import java.math.BigDecimal;import java.time.Instant;import java.util.List;
public final class PurchaseDtos{private PurchaseDtos(){}
 public record LineInput(@NotNull Long inventoryItemId,@NotNull @DecimalMin("0.001") BigDecimal quantity,@NotNull @PositiveOrZero BigDecimal unitPrice){}
 public record Input(@NotNull Long supplierId,@NotNull @PositiveOrZero BigDecimal taxes,@NotEmpty List<@Valid LineInput> items){}
 public record Line(Long inventoryItemId,String item,BigDecimal quantity,BigDecimal unitPrice,BigDecimal subtotal){}
 public record View(Long id,String number,Long supplierId,String supplier,Instant date,String status,BigDecimal subtotal,BigDecimal taxes,BigDecimal total,List<Line> items){}
}
