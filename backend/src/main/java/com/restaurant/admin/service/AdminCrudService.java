package com.restaurant.admin.service;
import com.restaurant.admin.dto.AdminDtos.*;
import com.restaurant.audit.service.AuditService;
import com.restaurant.employees.domain.Employee;
import com.restaurant.employees.repository.EmployeeRepository;
import com.restaurant.shared.exception.ApiException;
import com.restaurant.suppliers.domain.Supplier;
import com.restaurant.suppliers.repository.SupplierRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
@Service @RequiredArgsConstructor
public class AdminCrudService {
 private final EmployeeRepository employees;private final SupplierRepository suppliers;private final AuditService audit;
 @Transactional(readOnly=true) public List<EmployeeView> employees(){return employees.findByDeletedFalseOrderByLastNameAscFirstNameAsc().stream().map(this::view).toList();}
 @Transactional public EmployeeView saveEmployee(Long id,EmployeeInput r){var e=id==null?new Employee():employees.findById(id).orElseThrow(()->ApiException.notFound("Empleado",id));e.setFirstName(r.firstName());e.setLastName(r.lastName());e.setDocument(r.document());e.setJobTitle(r.jobTitle());e.setHireDate(r.hireDate());e.setActive(r.active());e.setBaseSalary(r.baseSalary());e.setShiftName(r.shiftName());employees.save(e);audit.record(id==null?"CREATE":"UPDATE","employees",e.getId(),null);return view(e);}
 @Transactional public void deleteEmployee(Long id){var e=employees.findById(id).orElseThrow(()->ApiException.notFound("Empleado",id));e.setDeleted(true);e.setActive(false);audit.record("DELETE","employees",id,null);}
 @Transactional(readOnly=true) public List<SupplierView> suppliers(){return suppliers.findByDeletedFalseOrderByLegalName().stream().map(this::view).toList();}
 @Transactional public SupplierView saveSupplier(Long id,SupplierInput r){var s=id==null?new Supplier():suppliers.findById(id).orElseThrow(()->ApiException.notFound("Proveedor",id));s.setLegalName(r.legalName());s.setTaxId(r.taxId());s.setPhone(r.phone());s.setEmail(r.email());s.setAddress(r.address());s.setLeadTimeDays(r.leadTimeDays()==null?0:r.leadTimeDays());s.setActive(r.active());suppliers.save(s);audit.record(id==null?"CREATE":"UPDATE","suppliers",s.getId(),null);return view(s);}
 @Transactional public void deleteSupplier(Long id){var s=suppliers.findById(id).orElseThrow(()->ApiException.notFound("Proveedor",id));s.setDeleted(true);s.setActive(false);audit.record("DELETE","suppliers",id,null);}
 private EmployeeView view(Employee e){return new EmployeeView(e.getId(),e.getFirstName(),e.getLastName(),e.getDocument(),e.getJobTitle(),e.getHireDate(),e.isActive(),e.getBaseSalary(),e.getShiftName());}
 private SupplierView view(Supplier s){return new SupplierView(s.getId(),s.getLegalName(),s.getTaxId(),s.getPhone(),s.getEmail(),s.getAddress(),s.getLeadTimeDays(),s.isActive());}
}
