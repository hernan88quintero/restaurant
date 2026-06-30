package com.restaurant.menu.domain;
import com.restaurant.shared.domain.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.util.*;
@Entity @Table(name="menu_items") @Getter @Setter @NoArgsConstructor
public class MenuItem extends BaseEntity {
    @Column(nullable=false,length=120) private String name;
    @Column(length=500) private String description;
    @Column(nullable=false,length=40) private String category;
    @Column(nullable=false,precision=14,scale=2) private BigDecimal price;
    @Column(length=500) private String imageUrl;
    @Column(nullable=false) private boolean available=true;
    @OneToMany(mappedBy="menuItem",cascade=CascadeType.ALL,orphanRemoval=true) private List<MenuItemIngredient> ingredients=new ArrayList<>();
}
