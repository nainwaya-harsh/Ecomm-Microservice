package com.ecom.product_service.service.Impl;

import com.ecom.product_service.DTO.ProductRequestDTO;
import com.ecom.product_service.DTO.ProductResponseDTO;
import com.ecom.product_service.entity.Category;
import com.ecom.product_service.entity.Product;
import com.ecom.product_service.repository.CategoryRepository;
import com.ecom.product_service.repository.ProductRepository;
import com.ecom.product_service.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    @Override
    public ProductResponseDTO createProduct(ProductRequestDTO productRequestDTO) {
        Category category=categoryRepository.findById(productRequestDTO.getCategoryId()).orElseThrow(()->new RuntimeException("Category Not Found"));

        Product product= Product.builder().name(productRequestDTO.getName())
                .description(productRequestDTO.getDescription())
                .price(productRequestDTO.getPrice())
                .stockQuantity(productRequestDTO.getStockQuantity())
                .category(category).build();

        Product savedProduct=productRepository.save(product);
        return mapToResponse(savedProduct);


    }

    @Override
    public ProductResponseDTO getProductById(String productId) {
        Product product=productRepository.findById(productId).orElseThrow(()->new RuntimeException("Product Not Found"));
        return mapToResponse(product);
    }

    @Override
    public List<ProductResponseDTO> getAllProducts() {
        return productRepository.findAll().stream().map(this::mapToResponse).toList();
    }

    @Override
    public ProductResponseDTO updateStock(String productId, Integer stockQuantity) {
        Product product=productRepository.findById(productId).orElseThrow(()->new RuntimeException("Product Not Found"));
        product.setStockQuantity(stockQuantity);
        productRepository.save(product);
        return mapToResponse(product);
    }

    @Override
    public String deleteProduct(String productId){
        Product product=productRepository.findById(productId).orElseThrow(()->new RuntimeException("No Product Found with this ID"));
        productRepository.delete(product);
        return "product deleted success";
    }

    private ProductResponseDTO mapToResponse(Product product) {
        return ProductResponseDTO.builder()
                .productId(product.getProductId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .stockQuantity(product.getStockQuantity())
                .categoryName(product.getCategory().getCategoryId())
                .build();
    }

}
