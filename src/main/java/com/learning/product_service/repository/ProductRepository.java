package com.learning.product_service.repository;

import com.learning.product_service.dto.request.ProductStatus;
import com.learning.product_service.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {
    boolean existsBySku(String sku);

    Page<Product> findByNameContainingIgnoreCase(
            String keyword,
            Pageable pageable
    );

    Page<Product> findByCategoryAndPriceBetween(
            String category,
            BigDecimal minPrice,
            BigDecimal maxPrice,
            Pageable pageable
    );

    Optional<Product> findByIdAndStatus(
            Long id,
            ProductStatus status
    );

    Page<Product> findByStatus(
            ProductStatus status,
            Pageable pageable
    );

    Page<Product> findByNameContainingIgnoreCaseAndStatus(
            String keyword,
            ProductStatus status,
            Pageable pageable
    );
}
