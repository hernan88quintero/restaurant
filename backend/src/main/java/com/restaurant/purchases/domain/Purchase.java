package com.restaurant.purchases.domain;
import com.restaurant.auth.domain.User;import com.restaurant.shared.domain.BaseEntity;import com.restaurant.suppliers.domain.Supplier;
import jakarta.persistence.*;import lombok.*;import java.math.BigDecimal;import java.time.Instant;import java.util.*;
@Entity @Table(name="purchases") @Getter @Setter @NoArgsConstructor
public class Purchase extends BaseEntity{
 public enum Status{DRAFT,CONFIRMED,CANCELLED}
 @ManyToOne(optional=false,fetch=FetchType.LAZY) private Supplier supplier;
 @Column(nullable=false,unique=true,length=40) private String purchaseNumber;
 @Column(nullable=false) private Instant purchaseDate=Instant.now();
 @Enumerated(EnumType.STRING) @Column(nullable=false) private Status status=Status.DRAFT;
 @Column(nullable=false,precision=14,scale=2) private BigDecimal subtotal=BigDecimal.ZERO;
 @Column(nullable=false,precision=14,scale=2) private BigDecimal taxes=BigDecimal.ZERO;
 @Column(nullable=false,precision=14,scale=2) private BigDecimal total=BigDecimal.ZERO;
 @ManyToOne(optional=false,fetch=FetchType.LAZY) private User createdBy;
 @OneToMany(mappedBy="purchase",cascade=CascadeType.ALL,orphanRemoval=true) private List<PurchaseDetail> details=new ArrayList<>();
}
