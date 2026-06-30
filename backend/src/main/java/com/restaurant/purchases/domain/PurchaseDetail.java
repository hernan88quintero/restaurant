package com.restaurant.purchases.domain;
import com.restaurant.inventory.domain.InventoryItem;import jakarta.persistence.*;import lombok.*;import java.math.BigDecimal;
@Entity @Table(name="purchase_details") @Getter @Setter @NoArgsConstructor
public class PurchaseDetail{
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false,fetch=FetchType.LAZY) private Purchase purchase;
 @ManyToOne(optional=false,fetch=FetchType.LAZY) private InventoryItem inventoryItem;
 @Column(nullable=false,precision=14,scale=3) private BigDecimal quantity;
 @Column(nullable=false,precision=14,scale=2) private BigDecimal unitPrice;
 @Column(nullable=false,precision=14,scale=2) private BigDecimal subtotal;
}
