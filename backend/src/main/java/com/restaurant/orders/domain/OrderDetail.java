package com.restaurant.orders.domain;
import com.restaurant.menu.domain.MenuItem;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
@Entity @Table(name="order_details") @Getter @Setter @NoArgsConstructor
public class OrderDetail {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(optional=false,fetch=FetchType.LAZY) private Order order;
    @ManyToOne(optional=false,fetch=FetchType.LAZY) private MenuItem menuItem;
    @Column(nullable=false) private Integer quantity;
    @Column(nullable=false,precision=14,scale=2) private BigDecimal unitPrice;
    @Column(length=300) private String notes;
}
