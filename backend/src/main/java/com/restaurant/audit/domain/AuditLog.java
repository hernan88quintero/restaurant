package com.restaurant.audit.domain;
import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;
@Entity @Table(name="audit_logs") @Getter @Setter @NoArgsConstructor
public class AuditLog {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false,length=160) private String username;
    @Column(nullable=false,length=60) private String action;
    @Column(nullable=false,length=80) private String entityType;
    @Column(length=60) private String entityId;
    @Column(columnDefinition="json") private String changesJson;
    @Column(length=64) private String ipAddress;
    @Column(nullable=false) private Instant createdAt=Instant.now();
}
