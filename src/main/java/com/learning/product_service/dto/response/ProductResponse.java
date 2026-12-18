package com.learning.product_service.dto.response;

import com.learning.product_service.dto.request.ProductStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ProductResponse(
        Long id,

        String name,

        String description,

        String sku,

        BigDecimal price,

        String category,

        String brand,

        String imageUrl,

        ProductStatus status,

        LocalDateTime createdAt,

        LocalDateTime updatedAt

) {
}
