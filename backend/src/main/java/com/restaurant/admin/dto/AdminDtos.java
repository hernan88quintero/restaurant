package com.restaurant.admin.dto;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.*;
public final class AdminDtos {
 private AdminDtos(){}
 public record EmployeeInput(@NotBlank String firstName,@NotBlank String lastName,String document,@NotBlank String jobTitle,
  @NotNull LocalDate hireDate,boolean active,@NotNull @PositiveOrZero BigDecimal baseSalary,String shiftName){}
 public record EmployeeView(Long id,String firstName,String lastName,String document,String jobTitle,LocalDate hireDate,boolean active,BigDecimal baseSalary,String shiftName){}
 public record SupplierInput(@NotBlank String legalName,@NotBlank String taxId,String phone,@Email String email,String address,@PositiveOrZero Integer leadTimeDays,boolean active){}
 public record SupplierView(Long id,String legalName,String taxId,String phone,String email,String address,Integer leadTimeDays,boolean active){}
}
