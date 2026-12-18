package com.learning.product_service.service.impl;

import com.learning.product_service.dto.request.CreateProductRequest;
import com.learning.product_service.dto.request.ProductStatus;
import com.learning.product_service.dto.request.UpdateProductRequest;
import com.learning.product_service.dto.response.ProductResponse;
import com.learning.product_service.entity.Product;
import com.learning.product_service.exception.DuplicateProductException;
import com.learning.product_service.exception.ProductNotFoundException;
import com.learning.product_service.mapper.ProductMapper;
import com.learning.product_service.repository.ProductRepository;
import com.learning.product_service.service.ProductService;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.stream.Stream;

@Service
public class ProductServiceImpl implements ProductService {


        private final ProductRepository productRepository;
        private final ProductMapper productMapper;

    public ProductServiceImpl(ProductRepository productRepository, ProductMapper productMapper) {
        this.productRepository = productRepository;
        this.productMapper = productMapper;
    }

    @Override
        @Transactional
        public ProductResponse createProduct(
                CreateProductRequest request) {

            // Check whether SKU already exists
            if (productRepository.existsBySku(request.sku())) {
                throw new DuplicateProductException(
                        "Product SKU already exists: " + request.sku()
                );
            }

            // Convert request DTO to entity
            Product product = productMapper.toEntity(request);

            // Set default values
            product.setStatus(ProductStatus.ACTIVE);
            product.setCreatedAt(LocalDateTime.now());
            product.setUpdatedAt(LocalDateTime.now());

            // Save product
            Product savedProduct = productRepository.save(product);

            // Convert entity to response DTO
            return productMapper.toResponse(savedProduct);
        }

        @Override
        public ProductResponse getProductById(Long id) {

            Product product = productRepository.findByIdAndStatus(id,ProductStatus.ACTIVE)
                    .orElseThrow(() ->
                            new ProductNotFoundException(
                                    "Product not found with ID: " + id
                            )
                    );

            return productMapper.toResponse(product);
        }

        @Override
        public Page<ProductResponse> getAllProducts(
                Pageable pageable) {

            return productRepository.findByStatus(ProductStatus.ACTIVE,pageable)
                    .map(productMapper::toResponse);
        }

        @Override
        @Transactional
        public ProductResponse updateProduct(
                Long id,
                UpdateProductRequest request) {

            Product product = productRepository.findById(id)
                    .orElseThrow(() ->
                            new ProductNotFoundException(
                                    "Product not found with ID: " + id
                            )
                    );

            // Update existing entity
            product.setName(request.name());
            product.setDescription(request.description());
            product.setPrice(request.price());
            product.setCategory(request.category());
            product.setBrand(request.brand());
            product.setImageUrl(request.imageUrl());
            product.setStatus(request.status());
            product.setUpdatedAt(LocalDateTime.now());

            Product updatedProduct = productRepository.save(product);

            return productMapper.toResponse(updatedProduct);
        }

    @Override
    @Transactional
    public ProductResponse updateProductStatusAsInActive(
            Long id) {

        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException(
                                "Product not found with ID: " + id
                        )
                );

        product.setStatus(ProductStatus.INACTIVE);
        product.setUpdatedAt(LocalDateTime.now());

        Product updatedProduct = productRepository.save(product);

        return productMapper.toResponse(updatedProduct);
    }

    @Override
    @Transactional
    public ProductResponse updateProductStatusAsDisContinued(
            Long id) {

        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException(
                                "Product not found with ID: " + id
                        )
                );

        product.setStatus(ProductStatus.DISCONTINUED);
        product.setUpdatedAt(LocalDateTime.now());

        Product updatedProduct = productRepository.save(product);

        return productMapper.toResponse(updatedProduct);
    }


    @Override
        @Transactional
        public void deleteProduct(Long id) {

            Product product = productRepository.findById(id)
                    .orElseThrow(() ->
                            new ProductNotFoundException(
                                    "Product not found with ID: " + id
                            )
                    );

            productRepository.delete(product);
        }

        @Override
        public Page<ProductResponse> searchProducts(
                String keyword,
                Pageable pageable) {

            return productRepository
                    .findByNameContainingIgnoreCaseAndStatus(keyword,ProductStatus.ACTIVE, pageable)
                    .map(productMapper::toResponse);
        }

        @Override
        public Page<ProductResponse> filterProducts(
                String category,
                BigDecimal minPrice,
                BigDecimal maxPrice,
                Pageable pageable) {

            return productRepository
                    .findByCategoryAndPriceBetween(
                            category, minPrice, maxPrice, pageable
                    )
                    .map(productMapper::toResponse);
        }
    }


