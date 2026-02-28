package com.martinmsq.store.repo;

import com.martinmsq.store.models.Order;
import com.martinmsq.store.models.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface OrderRepository extends JpaRepository<Order, UUID> {
    List<Order> findByUserId(UUID userId);
    List<Order> findByUserUsername(String username);
    List<Order> findByStatus(OrderStatus status);
    List<Order> findByUserIdAndStatus(UUID userId, OrderStatus status);
    List<Order> findByUserUsernameAndStatus(String username, OrderStatus status);
    List<Order> findByPurchasedAt(LocalDateTime purchasedAt);
    List<Order> findByPurchasedAtBetween(LocalDateTime start, LocalDateTime end);
}
