package com.restaurant.suppliers.repository;
import com.restaurant.suppliers.domain.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface SupplierRepository extends JpaRepository<Supplier,Long>{List<Supplier> findByDeletedFalseOrderByLegalName();}
