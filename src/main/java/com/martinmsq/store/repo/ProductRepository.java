package com.martinmsq.store.repo;

import com.martinmsq.store.models.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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
    Page<Product> findByEnabled(Boolean enabled, Pageable pageable);
    Page<Product> findByCategories_IdAndEnabledTrue(UUID categoryId, Pageable pageable);
    Page<Product> findByPriceLessThanEqualAndEnabledTrue(BigDecimal price, Pageable pageable);
    Page<Product> findByPriceLessThanEqualAndCategories_IdAndEnabledTrue(BigDecimal price, UUID categoryId, Pageable pageable);
}
