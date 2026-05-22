package com.martinmsq.store.repo;

import com.martinmsq.store.models.Order;
import com.martinmsq.store.models.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface OrderRepository extends JpaRepository<Order, UUID> {
    List<Order> findByUserId(UUID userId);
    List<Order> findByUserUsername(String username);
    List<Order> findByStatus(OrderStatus status);
    List<Order> findByPurchasedAtBetween(LocalDateTime start, LocalDateTime end);
    List<Order> findByTotalLessThanEqual(BigDecimal total);
    List<Order> findByTotalLessThanEqualAndPurchasedAtBetween(BigDecimal total, LocalDateTime start, LocalDateTime end);
}
