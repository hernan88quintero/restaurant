package com.restaurant.sales.repository;
import com.restaurant.sales.domain.Sale;
import org.springframework.data.jpa.repository.*;
import java.time.Instant;
import java.util.List;
public interface SaleRepository extends JpaRepository<Sale,Long>{
    @EntityGraph(attributePaths={"invoice"}) List<Sale> findBySoldAtBetweenOrderBySoldAtDesc(Instant from,Instant to);
}
