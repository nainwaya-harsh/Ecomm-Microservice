package com.api_gateway.api_gateway.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FallBackController {
    @GetMapping("/fallback/product-service")
    public ResponseEntity<String> fallbackProduct(){
        return ResponseEntity.ok("Product service is currently unavailable. Please try again later");
    }
}
