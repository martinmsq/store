package com.martinmsq.store.repo;

import com.martinmsq.store.models.Category;
import com.martinmsq.store.models.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Repository
public interface ProductRepository extends JpaRepository<Product, UUID> {
    List<Product> findByTitle(String title);
    List<Product> findByPrice(BigDecimal price);
    List<Product> findByPriceBetween(BigDecimal min, BigDecimal max);
    List<Product> findByEnabled(Boolean enabled);
    List<Product> findByCategories(List<Category> categories);
}
