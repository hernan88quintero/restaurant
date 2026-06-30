package com.restaurant.menu.domain;
import com.restaurant.inventory.domain.InventoryItem;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
@Entity @Table(name="menu_item_ingredients",uniqueConstraints=@UniqueConstraint(columnNames={"menu_item_id","inventory_item_id"}))
@Getter @Setter @NoArgsConstructor
public class MenuItemIngredient {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(optional=false,fetch=FetchType.LAZY) @JoinColumn(name="menu_item_id") private MenuItem menuItem;
    @ManyToOne(optional=false,fetch=FetchType.LAZY) @JoinColumn(name="inventory_item_id") private InventoryItem inventoryItem;
    @Column(nullable=false,precision=14,scale=3) private BigDecimal quantity;
}
