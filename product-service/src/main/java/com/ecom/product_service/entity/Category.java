package com.ecom.product_service.entity;

import com.ecom.product_service.config.IdGenerator;
import jakarta.persistence.*;
import jdk.jfr.DataAmount;
import lombok.*;

import java.util.List;

@Entity
//@Data // or we can use @getter or @setter
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Category {

    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String categoryId;
    private String name;
    private String description;
    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL)
    private List<Product> products;


    @PrePersist
    public void generateId(){
        if(this.categoryId==null){
            this.categoryId="cat-"+String.format("%05d", IdGenerator.getNextProductId());
        }
    }
}
