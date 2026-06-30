package com.restaurant.tables.repository;
import com.restaurant.tables.domain.RestaurantTable;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.*;
import java.util.*;
public interface RestaurantTableRepository extends JpaRepository<RestaurantTable,Long>{
    List<RestaurantTable> findByDeletedFalseOrderBySectorAscNumberAsc();
    @Lock(LockModeType.PESSIMISTIC_WRITE) @Query("select t from RestaurantTable t where t.id=:id and t.deleted=false")
    Optional<RestaurantTable> findForUpdate(Long id);
}
