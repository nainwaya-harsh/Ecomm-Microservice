package com.ecom.product_service.controller;

import com.ecom.product_service.DTO.CategoryRequestDTO;
import com.ecom.product_service.DTO.CategoryResponseDTO;
import com.ecom.product_service.DTO.ExtendedCategoryResponseDTO;
import com.ecom.product_service.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;

    @PostMapping
    public CategoryResponseDTO createCategory(@RequestBody  CategoryRequestDTO categoryRequestDTO){
        return categoryService.createCategory(categoryRequestDTO);
    }

    @GetMapping
    public List<ExtendedCategoryResponseDTO> getAllCategories(){
        return categoryService.getAllCategories();
    }

    @GetMapping("/{categoryId}")
    public ExtendedCategoryResponseDTO getCategoryId(@PathVariable String categoryId){
        return categoryService.getCategoryId(categoryId);
    }

    @PutMapping("/{categoryId}/update")
    public CategoryResponseDTO updateCategory(@PathVariable String categoryId, @RequestBody CategoryRequestDTO categoryRequestDTO){
        return  categoryService.updateCategory(categoryId,categoryRequestDTO);
    }

    @DeleteMapping("/{categoryId}")
    public String deleteCategory(@PathVariable String categoryId){
        categoryService.deleteCategory(categoryId);
        return "Category with "+categoryId+" deleted";
    }
}
