package com.ecom.product_service.service;

import com.ecom.product_service.DTO.CategoryRequestDTO;
import com.ecom.product_service.DTO.CategoryResponseDTO;
import com.ecom.product_service.DTO.ExtendedCategoryResponseDTO;

import java.util.List;

public interface CategoryService {
    CategoryResponseDTO createCategory(CategoryRequestDTO categoryRequestDTO);
    ExtendedCategoryResponseDTO getCategoryId(String categoryId);
    List<ExtendedCategoryResponseDTO> getAllCategories();
//    List<ExtendedCategoryResponseDTO> getAllExtendedCategories();

    CategoryResponseDTO updateCategory(String categoryId, CategoryRequestDTO categoryRequestDTO);
    void deleteCategory(String categoryId);
}
