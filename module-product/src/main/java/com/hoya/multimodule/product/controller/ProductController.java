package com.hoya.multimodule.product.controller;

import com.hoya.multimodule.common.response.ApiResponse;
import com.hoya.multimodule.product.domain.Product;
import com.hoya.multimodule.product.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Product>> getProduct(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok(productService.findById(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Product>> createProduct(@RequestBody CreateProductRequest request) {
        Product product = productService.create(request.name(), request.price());
        return ResponseEntity.ok(ApiResponse.ok(product));
    }

    public record CreateProductRequest(String name, long price) {}
}
