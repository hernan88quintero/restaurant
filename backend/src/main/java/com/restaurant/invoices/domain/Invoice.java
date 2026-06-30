package com.restaurant.invoices.domain;
import com.restaurant.orders.domain.Order;
import com.restaurant.shared.domain.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.*;
@Entity @Table(name="invoices") @Getter @Setter @NoArgsConstructor
public class Invoice extends BaseEntity {
    @Column(nullable=false,unique=true,length=30) private String invoiceNumber;
    @OneToOne(optional=false,fetch=FetchType.LAZY) private Order order;
    @Column(nullable=false) private Instant issuedAt;
    @Column(nullable=false,length=30) private String paymentMethod;
    @Column(nullable=false,precision=14,scale=2) private BigDecimal subtotal;
    @Column(nullable=false,precision=14,scale=2) private BigDecimal tip;
    @Column(nullable=false,precision=14,scale=2) private BigDecimal total;
    @OneToMany(mappedBy="invoice",cascade=CascadeType.ALL) private List<InvoiceDetail> details=new ArrayList<>();
}
