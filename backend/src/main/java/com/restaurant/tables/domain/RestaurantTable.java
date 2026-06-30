package com.restaurant.tables.domain;
import com.restaurant.shared.domain.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
@Entity @Table(name="restaurant_tables") @Getter @Setter @NoArgsConstructor
public class RestaurantTable extends BaseEntity {
    public enum Status { AVAILABLE,OCCUPIED,RESERVED,OUT_OF_SERVICE }
    @Column(nullable=false,unique=true) private Integer number;
    @Column(nullable=false) private Integer capacity;
    @Column(nullable=false,length=60) private String sector;
    @Enumerated(EnumType.STRING) @Column(nullable=false,length=30) private Status status=Status.AVAILABLE;
}
