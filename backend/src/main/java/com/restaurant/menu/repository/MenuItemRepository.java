package com.restaurant.menu.repository;
import com.restaurant.menu.domain.MenuItem;
import org.springframework.data.jpa.repository.*;
import java.util.*;
public interface MenuItemRepository extends JpaRepository<MenuItem,Long>{
    @EntityGraph(attributePaths={"ingredients","ingredients.inventoryItem"})
    List<MenuItem> findByDeletedFalseOrderByCategoryAscNameAsc();
    @EntityGraph(attributePaths={"ingredients","ingredients.inventoryItem"})
    Optional<MenuItem> findWithIngredientsById(Long id);
}
