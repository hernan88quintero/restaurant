package com.restaurant.sales.domain;
import com.restaurant.invoices.domain.Invoice;
import com.restaurant.shared.domain.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.Instant;
@Entity @Table(name="sales") @Getter @Setter @NoArgsConstructor
public class Sale extends BaseEntity {
    @OneToOne(optional=false,fetch=FetchType.LAZY) private Invoice invoice;
    @Column(nullable=false) private Instant soldAt;
    @Column(nullable=false,precision=14,scale=2) private BigDecimal total;
    @Column(nullable=false,length=30) private String paymentMethod;
}
