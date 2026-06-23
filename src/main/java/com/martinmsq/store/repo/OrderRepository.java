package com.martinmsq.store.repo;

import com.martinmsq.store.models.Order;
import com.martinmsq.store.models.OrderStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.parameters.P;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface OrderRepository extends JpaRepository<Order, UUID> {
    Page<Order> findByUserId(UUID userId, Pageable pageable);
    Page<Order> findByUserUsername(String username, Pageable pageable);
    Page<Order> findByStatus(OrderStatus status, Pageable pageable);
    Page<Order> findByPurchasedAtBetween(LocalDateTime start, LocalDateTime end, Pageable pageable);
    Page<Order> findByTotalLessThanEqual(BigDecimal total, Pageable pageable);
    Page<Order> findByTotalLessThanEqualAndPurchasedAtBetween(BigDecimal total, LocalDateTime start, LocalDateTime end, Pageable pageable);
}
