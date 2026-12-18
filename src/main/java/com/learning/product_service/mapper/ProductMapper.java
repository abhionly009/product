package com.learning.product_service.mapper;

import com.learning.product_service.dto.request.CreateProductRequest;
import com.learning.product_service.dto.response.ProductResponse;
import com.learning.product_service.entity.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

        public Product toEntity(CreateProductRequest request) {

            Product product = new Product();

            product.setName(request.name());
            product.setDescription(request.description());
            product.setSku(request.sku());
            product.setPrice(request.price());
            product.setCategory(request.category());
            product.setBrand(request.brand());
            product.setImageUrl(request.imageUrl());

            return product;
        }

        public ProductResponse toResponse(Product product) {

            return new ProductResponse(
                    product.getId(),
                    product.getName(),
                    product.getDescription(),
                    product.getSku(),
                    product.getPrice(),
                    product.getCategory(),
                    product.getBrand(),
                    product.getImageUrl(),
                    product.getStatus(),
                    product.getCreatedAt(),
                    product.getUpdatedAt()
            );
        }


}
