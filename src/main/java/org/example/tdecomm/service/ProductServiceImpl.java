package org.example.tdecomm.service;

import org.example.tdecomm.model.Product;
import org.example.tdecomm.model.Category;
import org.example.tdecomm.model.Subcategory;
import org.example.tdecomm.model.DeviceCondition;
import org.example.tdecomm.model.PhoneSpecification;
import org.example.tdecomm.repository.ProductRepository;
import org.example.tdecomm.repository.CategoryRepository;
import org.example.tdecomm.repository.SubcategoryRepository;
import org.example.tdecomm.repository.ProductSpecifications;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final SubcategoryRepository subcategoryRepository;

    public ProductServiceImpl(ProductRepository productRepository,
                              CategoryRepository categoryRepository,
                              SubcategoryRepository subcategoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
        this.subcategoryRepository = subcategoryRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Product> getPublicCatalog(String categoryCode, String subcategoryCode, String brand, DeviceCondition condition, BigDecimal maxPrice) {
        Specification<Product> spec = ProductSpecifications.getPublicCatalogProducts(categoryCode, subcategoryCode, brand, condition, maxPrice);
        return productRepository.findAll(spec);
    }

    @Override
    @Transactional(readOnly = true)
    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with ID: " + id));
    }

    @Override
    public Product createProduct(Product product) {
        // Resolve dynamic Category relation
        if (product.getCategory() != null && product.getCategory().getId() != null) {
            Category cat = categoryRepository.findById(product.getCategory().getId())
                    .orElseThrow(() -> new RuntimeException("Category not found with ID: " + product.getCategory().getId()));
            product.setCategory(cat);
        }

        // Resolve dynamic Subcategory relation
        if (product.getSubcategory() != null && product.getSubcategory().getId() != null) {
            Subcategory sub = subcategoryRepository.findById(product.getSubcategory().getId())
                    .orElseThrow(() -> new RuntimeException("Subcategory not found with ID: " + product.getSubcategory().getId()));
            product.setSubcategory(sub);
        }

        // 1. Isolate incoming child specifications so the initial parent save passes without empty ID exceptions
        PhoneSpecification spec = product.getPhoneSpecification();
        product.setPhoneSpecification(null);

        // 2. Persist parent to generate the authentic auto-increment identity key from Supabase
        Product savedProduct = productRepository.save(product);

        // 3. If the listing type contains smartphone specs, link the generated ID down as the shared key
        if (savedProduct.getCategory() != null && "PHONE".equals(savedProduct.getCategory().getCode()) && spec != null) {
            spec.setProductId(savedProduct.getId()); // Map the parent ID onto the child primary column

            // FIX: Enforce validation to populate modelName to clear SQL not-null constraints automatically
            if (spec.getModelName() == null || spec.getModelName().isBlank()) {
                spec.setModelName(savedProduct.getTitle());
            }

            savedProduct.setPhoneSpecification(spec);

            // 4. Update the complete bidirectional mapping table context
            return productRepository.save(savedProduct);
        }

        return savedProduct;
    }

    @Override
    public Product updateProduct(Long id, Product productDetails) {
        Product existingProduct = getProductById(id);

        existingProduct.setTitle(productDetails.getTitle());
        existingProduct.setDescription(productDetails.getDescription());
        existingProduct.setPrice(productDetails.getPrice());
        existingProduct.setDeviceCondition(productDetails.getDeviceCondition());
        existingProduct.setInstagramVideoUrl(productDetails.getInstagramVideoUrl());
        existingProduct.setYoutubeVideoUrl(productDetails.getYoutubeVideoUrl());

        // Resolve dynamic Category relation
        if (productDetails.getCategory() != null && productDetails.getCategory().getId() != null) {
            Category cat = categoryRepository.findById(productDetails.getCategory().getId())
                    .orElseThrow(() -> new RuntimeException("Category not found with ID: " + productDetails.getCategory().getId()));
            existingProduct.setCategory(cat);
        }

        // Resolve dynamic Subcategory relation
        if (productDetails.getSubcategory() != null && productDetails.getSubcategory().getId() != null) {
            Subcategory sub = subcategoryRepository.findById(productDetails.getSubcategory().getId())
                    .orElseThrow(() -> new RuntimeException("Subcategory not found with ID: " + productDetails.getSubcategory().getId()));
            existingProduct.setSubcategory(sub);
        } else {
            existingProduct.setSubcategory(null);
        }

        // Update Phone Specifics cleanly if present
        if (productDetails.getPhoneSpecification() != null) {
            if (existingProduct.getPhoneSpecification() != null) {
                existingProduct.getPhoneSpecification().setBrand(productDetails.getPhoneSpecification().getBrand());
                existingProduct.getPhoneSpecification().setModelName(productDetails.getPhoneSpecification().getModelName());
                existingProduct.getPhoneSpecification().setStorageCapacity(productDetails.getPhoneSpecification().getStorageCapacity());
                existingProduct.getPhoneSpecification().setColor(productDetails.getPhoneSpecification().getColor());
            } else {
                productDetails.getPhoneSpecification().setProductId(existingProduct.getId());
                existingProduct.setPhoneSpecification(productDetails.getPhoneSpecification());
            }
        }

        // Handle image collection replacement safely
        existingProduct.getImages().clear();
        if (productDetails.getImages() != null) {
            existingProduct.getImages().addAll(productDetails.getImages());
        }

        return productRepository.save(existingProduct);
    }

    @Override
    public Product toggleSoldStatus(Long id, boolean isSold) {
        Product product = getProductById(id);
        product.markAsSold(isSold); // Leverages the entity logic we wrote to handle temporal window timestamps
        return productRepository.save(product);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Product> getAdminInventory(Boolean showOnlySold) {
        Specification<Product> spec = ProductSpecifications.getAdminInventory(showOnlySold);
        return productRepository.findAll(spec);
    }

    @Override
    public void deleteProduct(Long id) {
        Product product = getProductById(id);
        productRepository.delete(product);
    }
}