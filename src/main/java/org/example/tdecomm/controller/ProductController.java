package org.example.tdecomm.controller;

import org.example.tdecomm.model.Product;
import org.example.tdecomm.model.Category;
import org.example.tdecomm.model.DeviceCondition;
import org.example.tdecomm.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/products")
//@CrossOrigin(origins = "*") // Allows your Vite frontend to talk to this backend smoothly
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    /**
     * GET /api/products
     * Public endpoint for customers to view active inventory and items sold within 3 days.
     * Supports multi-parameter filtering (category, brand, condition, max price).
     */
    @GetMapping
    public ResponseEntity<List<Product>> getPublicCatalog(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String subcategory,
            @RequestParam(required = false) String brand,
            @RequestParam(required = false) DeviceCondition condition,
            @RequestParam(required = false) BigDecimal maxPrice) {

        List<Product> products = productService.getPublicCatalog(category, subcategory, brand, condition, maxPrice);
        return ResponseEntity.ok(products);
    }

    /**
     * GET /api/products/{id}
     * Public endpoint to view details of a specific device before triggering the WhatsApp inquiry.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        try {
            Product product = productService.getProductById(id);
            return ResponseEntity.ok(product);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}