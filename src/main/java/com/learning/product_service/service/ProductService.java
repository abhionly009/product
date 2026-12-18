package com.learning.product_service.service;

import com.learning.product_service.dto.request.CreateProductRequest;
import com.learning.product_service.dto.request.UpdateProductRequest;
import com.learning.product_service.dto.response.ProductResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;

public interface ProductService {

        ProductResponse createProduct(
                CreateProductRequest request
        );

        ProductResponse getProductById(Long id);

        Page<ProductResponse> getAllProducts(Pageable pageable);

        ProductResponse updateProduct(
                Long id,
                UpdateProductRequest request
        );

        ProductResponse updateProductStatusAsInActive(Long id);

        ProductResponse updateProductStatusAsDisContinued(Long id);

        void deleteProduct(Long id);

        Page<ProductResponse> searchProducts(
                String keyword,
                Pageable pageable
        );

        Page<ProductResponse> filterProducts(
                String category,
                BigDecimal minPrice,
                BigDecimal maxPrice,
                Pageable pageable
        );

}
