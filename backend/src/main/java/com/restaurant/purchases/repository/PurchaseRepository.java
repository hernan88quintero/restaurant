package com.restaurant.purchases.repository;
import com.restaurant.purchases.domain.Purchase;import org.springframework.data.jpa.repository.*;import java.util.*;
public interface PurchaseRepository extends JpaRepository<Purchase,Long>{
 @EntityGraph(attributePaths={"supplier","createdBy","details","details.inventoryItem"}) List<Purchase> findByDeletedFalseOrderByPurchaseDateDesc();
 @EntityGraph(attributePaths={"supplier","createdBy","details","details.inventoryItem"}) Optional<Purchase> findDetailedById(Long id);
}
