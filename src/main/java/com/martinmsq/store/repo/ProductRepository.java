package com.martinmsq.store.repo;

import com.martinmsq.store.models.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ProductRepository extends JpaRepository<Product, UUID> {
    Optional<Product> findByIdAndEnabledTrue(UUID id);
    List<Product> findByTitleAndEnabledTrue(String title);
    List<Product> findByEnabled(Boolean enabled);
    List<Product> findByCategories_IdAndEnabledTrue(UUID categoryId);
    List<Product> findByPriceLessThanEqualAndEnabledTrue(BigDecimal price);
    List<Product> findByPriceLessThanEqualAndCategories_IdAndEnabledTrue(BigDecimal price, UUID categoryId);
}
