package com.restaurant.inventory.domain;
import com.restaurant.shared.domain.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
@Entity @Table(name="inventory_items") @Getter @Setter @NoArgsConstructor
public class InventoryItem extends BaseEntity {
    @Column(nullable=false,unique=true,length=40) private String sku;
    @Column(nullable=false,length=120) private String name;
    @Column(nullable=false,length=20) private String unit;
    @Column(nullable=false,precision=14,scale=3) private BigDecimal currentStock=BigDecimal.ZERO;
    @Column(nullable=false,precision=14,scale=3) private BigDecimal minimumStock=BigDecimal.ZERO;
    @Column(nullable=false,precision=14,scale=2) private BigDecimal purchasePrice=BigDecimal.ZERO;
    private LocalDate expirationDate;
    @Column(nullable=false) private boolean active=true;
}
