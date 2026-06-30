package com.restaurant.auth.config;
import com.restaurant.auth.domain.Permission;
import com.restaurant.auth.domain.Role;
import com.restaurant.auth.domain.User;
import com.restaurant.auth.repository.PermissionRepository;
import com.restaurant.auth.repository.RoleRepository;
import com.restaurant.auth.repository.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
@Configuration
public class InitialAdminConfig {
 @Bean CommandLineRunner initializeAdmin(UserRepository users,RoleRepository roles,
   PermissionRepository permissions,PasswordEncoder encoder,
   @Value("${app.admin.username}") String username,
   @Value("${app.admin.password}") String password,
   @Value("${app.admin.email}") String email){
   return args->createInitialAdmin(users,roles,permissions,encoder,username,password,email);
 }

 @Transactional
 void createInitialAdmin(UserRepository users,RoleRepository roles,PermissionRepository permissions,
   PasswordEncoder encoder,String username,String password,String email){
   if(users.count()>0)return;

   var definitions=List.of(
     new String[]{"TABLES_WRITE","Administrar mesas"},
     new String[]{"MENU_WRITE","Administrar menú"},
     new String[]{"INVENTORY_WRITE","Administrar inventario"},
     new String[]{"ORDERS_WRITE","Administrar pedidos"},
     new String[]{"INVOICES_WRITE","Facturar"},
     new String[]{"AUDIT_READ","Consultar auditoría"},
     new String[]{"ADMIN","Administración general"}
   );
   definitions.forEach(d->{
     if(permissions.findByCode(d[0]).isEmpty()){
       var permission=new Permission();
       permission.setCode(d[0]);permission.setName(d[1]);
       permissions.save(permission);
     }
   });
   var adminRole=roles.findByName("ROLE_ADMIN").orElseGet(()->{
     var role=new Role();
     role.setName("ROLE_ADMIN");
     return role;
   });
   adminRole.getPermissions().addAll(permissions.findAll());
   adminRole=roles.save(adminRole);

   var admin=new User();
   admin.setFullName(username);
   admin.setEmail(email.toLowerCase());
   admin.setPasswordHash(encoder.encode(password));
   admin.getRoles().add(adminRole);
   users.save(admin);
 }
}
