package com.restaurant.suppliers.domain;
import com.restaurant.shared.domain.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
@Entity @Table(name="suppliers") @Getter @Setter @NoArgsConstructor
public class Supplier extends BaseEntity {
 @Column(nullable=false,length=160) private String legalName;
 @Column(nullable=false,unique=true,length=40) private String taxId;
 @Column(length=50) private String phone;
 @Column(length=160) private String email;
 @Column(length=250) private String address;
 @Column(nullable=false) private Integer leadTimeDays=0;
 @Column(nullable=false) private boolean active=true;
}
