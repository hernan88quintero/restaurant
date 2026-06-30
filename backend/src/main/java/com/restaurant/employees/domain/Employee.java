package com.restaurant.employees.domain;
import com.restaurant.shared.domain.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
@Entity @Table(name="employees") @Getter @Setter @NoArgsConstructor
public class Employee extends BaseEntity {
 @Column(nullable=false,length=80) private String firstName;
 @Column(nullable=false,length=80) private String lastName;
 @Column(unique=true,length=40) private String document;
 @Column(nullable=false,length=80) private String jobTitle;
 @Column(nullable=false) private LocalDate hireDate;
 @Column(nullable=false) private boolean active=true;
 @Column(nullable=false,precision=14,scale=2) private BigDecimal baseSalary=BigDecimal.ZERO;
 @Column(length=60) private String shiftName;
}
