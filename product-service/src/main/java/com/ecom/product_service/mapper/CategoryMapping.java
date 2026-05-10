package com.ecom.product_service.mapper;

import com.ecom.product_service.DTO.CategoryResponseDTO;
import com.ecom.product_service.DTO.ProductResponseDTO;
import com.ecom.product_service.entity.Category;
import com.ecom.product_service.entity.Product;

public class CategoryMapping {

    public static CategoryResponseDTO toCategoryResponseDTO(Category category) {
        return CategoryResponseDTO.builder()
                .categoryId(category.getCategoryId())
                .name(category.getName())
                .description(category.getDescription()).build();
    }

    public static Category toCategoryEntity(CategoryResponseDTO categoryResponseDTO) {
        return Category.builder()
                .categoryId(categoryResponseDTO.getCategoryId())
                .name(categoryResponseDTO.getName())
                .description(categoryResponseDTO.getDescription()).build();
    }
}
