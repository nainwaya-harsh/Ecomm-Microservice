package com.ecom.product_service.mapper;

import com.ecom.product_service.DTO.ProductResponseDTO;
import com.ecom.product_service.entity.Product;

public class ProductMapping {

    public static ProductResponseDTO toProductResponseDTO(Product product){
        return ProductResponseDTO.builder()
                .productId(product.getProductId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .stockQuantity(product.getStockQuantity())
                .inStock(product.getInStock())
                .categoryName(product.getCategory().getName()).build();
    }

    public static Product toProductEntity(ProductResponseDTO productResponseDTO){
        return Product.builder()
                .productId(productResponseDTO.getProductId())
                .name(productResponseDTO.getName())
                .description(productResponseDTO.getDescription())
                .price(productResponseDTO.getPrice())
                .stockQuantity(productResponseDTO.getStockQuantity())
                .inStock(productResponseDTO.getInStock()).build();

    }
}
