package com.restaurant.auth.domain;
import jakarta.persistence.*;
import lombok.*;
import java.util.*;
@Entity @Table(name="roles") @Getter @Setter @NoArgsConstructor
public class Role {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false,unique=true,length=40) private String name;
    @ManyToMany(fetch=FetchType.EAGER)
    @JoinTable(name="role_permissions",joinColumns=@JoinColumn(name="role_id"),inverseJoinColumns=@JoinColumn(name="permission_id"))
    private Set<Permission> permissions=new HashSet<>();
}
