package com.restaurant.orders.repository;
import com.restaurant.orders.domain.Order;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.*;
import java.util.*;
public interface OrderRepository extends JpaRepository<Order,Long>{
    @EntityGraph(attributePaths={"restaurantTable","employee","details","details.menuItem"})
    Optional<Order> findDetailedById(Long id);
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select distinct o from Order o left join fetch o.details d left join fetch d.menuItem where o.id=:id")
    Optional<Order> findForUpdate(Long id);
    Optional<Order> findFirstByRestaurantTableIdAndStatusIn(Long tableId,Collection<Order.Status> statuses);
    boolean existsByRestaurantTableIdAndStatusIn(Long tableId,Collection<Order.Status> statuses);
}
