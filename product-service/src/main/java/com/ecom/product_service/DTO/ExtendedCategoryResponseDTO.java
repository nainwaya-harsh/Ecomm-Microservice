package com.ecom.product_service.DTO;

import com.ecom.product_service.entity.Product;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
public class ExtendedCategoryResponseDTO extends CategoryResponseDTO{
    List<ProductResponseDTO> products;

    public ExtendedCategoryResponseDTO(String categoryId, String name,String description, List<ProductResponseDTO> products){
        super(categoryId,name,description);
        this.products=products;
    }
}
