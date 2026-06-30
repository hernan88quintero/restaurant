package com.restaurant.invoices.domain;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
@Entity @Table(name="invoice_details") @Getter @Setter @NoArgsConstructor
public class InvoiceDetail {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(optional=false,fetch=FetchType.LAZY) private Invoice invoice;
    @Column(nullable=false,length=120) private String productName;
    @Column(nullable=false) private Integer quantity;
    @Column(nullable=false,precision=14,scale=2) private BigDecimal unitPrice;
    @Column(nullable=false,precision=14,scale=2) private BigDecimal subtotal;
}
