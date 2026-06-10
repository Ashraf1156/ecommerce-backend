package org.example.tdecomm.service;

import org.example.tdecomm.model.Product;
import org.example.tdecomm.model.DeviceCondition;
import java.math.BigDecimal;
import java.util.List;

public interface ProductService {
    // Public Facing Methods
    List<Product> getPublicCatalog(String categoryCode, String subcategoryCode, String brand, DeviceCondition condition, BigDecimal maxPrice);
    Product getProductById(Long id);

    // Admin Panel Methods
    Product createProduct(Product product);
    Product updateProduct(Long id, Product productDetails);
    Product toggleSoldStatus(Long id, boolean isSold);
    List<Product> getAdminInventory(Boolean showOnlySold);
    void deleteProduct(Long id);
}