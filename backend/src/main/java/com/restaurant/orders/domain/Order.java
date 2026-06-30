package com.restaurant.orders.domain;
import com.restaurant.auth.domain.User;
import com.restaurant.shared.domain.BaseEntity;
import com.restaurant.tables.domain.RestaurantTable;
import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;
import java.util.*;
@Entity @Table(name="orders") @Getter @Setter @NoArgsConstructor
public class Order extends BaseEntity {
    public enum Status { OPEN,PREPARING,SERVED,CLOSED,CANCELLED }
    @ManyToOne(optional=false,fetch=FetchType.LAZY) private RestaurantTable restaurantTable;
    @ManyToOne(optional=false,fetch=FetchType.LAZY) private User employee;
    @Enumerated(EnumType.STRING) @Column(nullable=false,length=20) private Status status=Status.OPEN;
    @Column(nullable=false) private Instant openedAt=Instant.now();
    private Instant closedAt;
    @OneToMany(mappedBy="order",cascade=CascadeType.ALL,orphanRemoval=true) private List<OrderDetail> details=new ArrayList<>();
}
