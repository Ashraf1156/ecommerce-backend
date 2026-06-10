package org.example.tdecomm.controller;

import org.example.tdecomm.model.Product;
import org.example.tdecomm.service.ProductService;
import org.example.tdecomm.service.StorageService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/products")
// RESTRICTED: Removed legacy wildcard @CrossOrigin to allow central SecurityConfig bean settings to rule rules smoothly
public class AdminProductController {

    private final ProductService productService;
    private final StorageService storageService;

    public AdminProductController(ProductService productService, StorageService storageService) {
        this.productService = productService;
        this.storageService = storageService;
    }

    /**
     * GET /api/admin/products
     * Admin view to inspect all products, optionally filtering by active inventory or archival sold records.
     */
    @GetMapping
    public ResponseEntity<List<Product>> getAdminInventory(@RequestParam(required = false) Boolean showOnlySold) {
        List<Product> inventory = productService.getAdminInventory(showOnlySold);
        return ResponseEntity.ok(inventory);
    }

    /**
     * POST /api/admin/products
     * Admin inserts a new phone or accessory into the database.
     */
    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product product) {
        Product createdProduct = productService.createProduct(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdProduct);
    }

    /**
     * POST /api/admin/products/upload-asset
     * Uploads phone condition verification images directly to Cloudflare R2 bucket.
     * FIXED: Returns a JSON mapping payload structure matching frontend uploader expectations.
     */
    @PostMapping("/upload-asset")
    public ResponseEntity<?> uploadAsset(@RequestParam("file") MultipartFile file) {
        try {
            String assetUrl = storageService.uploadFile(file);
            // Returns formatted JSON context rather than basic unquoted characters
            return ResponseEntity.ok(Map.of("imageUrl", assetUrl));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Media stream upload failed: " + e.getMessage()));
        }
    }

    /**
     * PUT /api/admin/products/{id}
     * Admin updates configurations, specifications, descriptions, or prices.
     */
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id, @RequestBody Product productDetails) {
        try {
            Product updatedProduct = productService.updateProduct(id, productDetails);
            return ResponseEntity.ok(updatedProduct);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * PATCH /api/admin/products/{id}/toggle-sold
     * FIXED: Changed parameter bindings to map dynamic inbound payload bodies safely.
     */
    @PatchMapping("/{id}/toggle-sold")
    public ResponseEntity<?> toggleSoldStatus(
            @PathVariable Long id,
            @RequestBody Map<String, Boolean> requestBody) {
        try {
            // Polymorphic extraction fallback checks handling key names safely
            Boolean isSold = requestBody.get("sold");
            if (isSold == null) {
                isSold = requestBody.get("isSold");
            }

            if (isSold == null) {
                return ResponseEntity.badRequest().body(Map.of("error", "Required property 'sold' is missing from request body."));
            }

            Product updatedProduct = productService.toggleSoldStatus(id, isSold);
            return ResponseEntity.ok(updatedProduct);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * DELETE /api/admin/products/{id}
     * Permanently deletes a record out of the persistent storage layer.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        try {
            productService.deleteProduct(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}