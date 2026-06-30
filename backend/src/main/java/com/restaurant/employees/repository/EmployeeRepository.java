package com.restaurant.employees.repository;
import com.restaurant.employees.domain.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface EmployeeRepository extends JpaRepository<Employee,Long>{List<Employee> findByDeletedFalseOrderByLastNameAscFirstNameAsc();}
