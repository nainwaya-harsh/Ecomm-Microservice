package com.ecom.product_service.controller;

import com.ecom.product_service.DTO.ProductRequestDTO;
import com.ecom.product_service.DTO.ProductResponseDTO;
import com.ecom.product_service.service.ProductService;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    public ProductResponseDTO createProduct(@RequestBody ProductRequestDTO productRequestDTO){
        return productService.createProduct(productRequestDTO);
    }

    @GetMapping("/{productId}")
    public ProductResponseDTO getProductById(@PathVariable String productId){
        return productService.getProductById(productId);
    }

    @GetMapping
    public List<ProductResponseDTO> getAllProducts(){
        return productService.getAllProducts();
    }

    @PatchMapping("/{productId}/stock")
    public ProductResponseDTO updateStock(@PathVariable String productId, @RequestParam Integer stockQuantity){
        return productService.updateStock(productId,stockQuantity);
    }

    @DeleteMapping("/{productId}")
    public String deleteProduct(@PathVariable String productId){
        productService.deleteProduct(productId);
        return "Product with "+ productId+" deleted sucessfully ";
    }
}
