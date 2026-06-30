package com.restaurant.inventory.domain;
import com.restaurant.shared.domain.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
@Entity @Table(name="stock_movements") @Getter @Setter @NoArgsConstructor
public class StockMovement extends BaseEntity {
    public enum Type { PURCHASE, SALE, ADJUSTMENT_IN, ADJUSTMENT_OUT, WASTE }
    @ManyToOne(optional=false,fetch=FetchType.LAZY) private InventoryItem item;
    @Enumerated(EnumType.STRING) @Column(nullable=false,length=30) private Type type;
    @Column(nullable=false,precision=14,scale=3) private BigDecimal quantity;
    @Column(nullable=false,precision=14,scale=3) private BigDecimal previousStock;
    @Column(nullable=false,precision=14,scale=3) private BigDecimal resultingStock;
    @Column(length=40) private String referenceType;
    private Long referenceId;
    @Column(length=250) private String notes;
}
