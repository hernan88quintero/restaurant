package com.restaurant.inventory.repository;
import com.restaurant.inventory.domain.InventoryItem;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.time.LocalDate;
import java.util.*;
public interface InventoryItemRepository extends JpaRepository<InventoryItem,Long>{
    List<InventoryItem> findByDeletedFalseOrderByName();
    @Lock(LockModeType.PESSIMISTIC_WRITE) @Query("select i from InventoryItem i where i.id=:id and i.deleted=false")
    Optional<InventoryItem> findForUpdate(@Param("id") Long id);
    @Query("select i from InventoryItem i where i.deleted=false and i.currentStock<=i.minimumStock") List<InventoryItem> lowStock();
    List<InventoryItem> findByDeletedFalseAndExpirationDateBetween(LocalDate from,LocalDate to);
}
