package com.restaurant.invoices.repository;
import com.restaurant.invoices.domain.Invoice;
import org.springframework.data.jpa.repository.*;
import java.util.*;
public interface InvoiceRepository extends JpaRepository<Invoice,Long>{
    boolean existsByOrderId(Long orderId);
    @EntityGraph(attributePaths={"order","order.restaurantTable","order.employee","details"}) Optional<Invoice> findDetailedById(Long id);
}
