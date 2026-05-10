package com.ecom.product_service.service.Impl;

import com.ecom.product_service.DTO.CategoryRequestDTO;
import com.ecom.product_service.DTO.CategoryResponseDTO;
import com.ecom.product_service.DTO.ExtendedCategoryResponseDTO;
import com.ecom.product_service.entity.Category;
import com.ecom.product_service.entity.Product;
import com.ecom.product_service.mapper.CategoryMapping;
import com.ecom.product_service.mapper.ProductMapping;
import com.ecom.product_service.repository.CategoryRepository;
import com.ecom.product_service.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    @Override
    public CategoryResponseDTO createCategory(CategoryRequestDTO categoryRequestDTO) {
        Category category=Category.builder()
                .name(categoryRequestDTO.getName())
                .description(categoryRequestDTO.getDescription()).build();

        Category savedCategory=categoryRepository.save(category);
        return CategoryMapping.toCategoryResponseDTO(savedCategory);
    }

    @Override
    public ExtendedCategoryResponseDTO getCategoryId(String categoryId) {
        Category category=categoryRepository.findById(categoryId).orElseThrow(()-> new RuntimeException("Category Not Found"));
        return convertToExtendedCategoryResponseDTO(category);
    }


    @Override
    public List<ExtendedCategoryResponseDTO> getAllCategories() {
        List<Category> categoryList=categoryRepository.findAll();
        List<ExtendedCategoryResponseDTO> categoryResponseDTOS=new ArrayList<>();

        for(Category category:categoryList){
            ExtendedCategoryResponseDTO categoryResponseDTO=convertToExtendedCategoryResponseDTO(category);

            categoryResponseDTOS.add(categoryResponseDTO);
        }
        return categoryResponseDTOS;
    }


    @Override
    public CategoryResponseDTO updateCategory(String categoryId, CategoryRequestDTO categoryRequestDTO) {
       Category category=categoryRepository.findById(categoryId).orElseThrow(()->new RuntimeException("Category Not Found"));
       category.setName(categoryRequestDTO.getName());
       category.setDescription(categoryRequestDTO.getDescription());
       Category updatedCategory=categoryRepository.save(category);
       return CategoryMapping.toCategoryResponseDTO(updatedCategory);
    }

    @Override
    public void deleteCategory(String categoryId) {
        Category category=categoryRepository.findById(categoryId).orElseThrow(()->new RuntimeException("No Category Found with this ID"));
        categoryRepository.delete(category);
        return;
    }


    private ExtendedCategoryResponseDTO convertToExtendedCategoryResponseDTO(Category category){
        List<Product> productList=category.getProducts();
        return new ExtendedCategoryResponseDTO(category.getCategoryId(), category.getName(), category.getDescription(), productList.stream().map(ProductMapping::toProductResponseDTO).toList());
    }
}
