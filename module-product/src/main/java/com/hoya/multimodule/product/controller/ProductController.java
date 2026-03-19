package com.hoya.multimodule.product.controller;

import com.hoya.multimodule.common.response.ApiResponse;
import com.hoya.multimodule.product.dto.request.CreateProductRequest;
import com.hoya.multimodule.product.dto.response.ProductResponse;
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
    public ResponseEntity<ApiResponse<ProductResponse>> getProduct(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok(productService.findById(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ProductResponse>> createProduct(@RequestBody CreateProductRequest request) {
        return ResponseEntity.ok(ApiResponse.ok(productService.create(request.name(), request.price())));
    }
}
