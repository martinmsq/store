package com.martinmsq.store.repo;

import com.martinmsq.store.models.Cart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface CartRepository extends JpaRepository<Cart, UUID> {
    Cart findByUserId(UUID id);
    Cart findByUser_Username(String username);
}
