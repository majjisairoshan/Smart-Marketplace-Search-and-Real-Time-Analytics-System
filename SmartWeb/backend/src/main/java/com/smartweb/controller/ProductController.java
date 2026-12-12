package com.smartweb.controller;

import com.smartweb.model.Product;
import com.smartweb.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:3000", "http://127.0.0.1:5173"})
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.ok(productService.getAllProducts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProduct(@PathVariable Long id) {
        return productService.getProductById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Baseline linear search endpoint (Session 1)
     * Example: GET /api/products/search/baseline?category=Laptops&maxPrice=60000
     */
    @GetMapping("/search/baseline")
    public ResponseEntity<Map<String, Object>> baselineSearch(
            @RequestParam(defaultValue = "Laptops") String category,
            @RequestParam(defaultValue = "60000") BigDecimal maxPrice) {
        Map<String, Object> result = productService.linearSearchInStockBelowPrice(category, maxPrice);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/metrics/baseline")
    public ResponseEntity<Map<String, Object>> getBaselineMetrics() {
        return ResponseEntity.ok(productService.getBaselineMetrics());
    }

    @GetMapping("/count")
    public ResponseEntity<Map<String, Object>> getCount() {
        return ResponseEntity.ok(Map.of("count", productService.getCatalogueSize()));
    }

    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product product) {
        return ResponseEntity.ok(productService.saveProduct(product));
    }
}
