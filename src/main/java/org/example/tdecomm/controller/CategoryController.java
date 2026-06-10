package org.example.tdecomm.controller;

import org.example.tdecomm.model.Category;
import org.example.tdecomm.model.Subcategory;
import org.example.tdecomm.repository.CategoryRepository;
import org.example.tdecomm.repository.SubcategoryRepository;
import org.example.tdecomm.repository.ProductRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CategoryController {

    private final CategoryRepository categoryRepository;
    private final SubcategoryRepository subcategoryRepository;
    private final ProductRepository productRepository;

    public CategoryController(CategoryRepository categoryRepository, 
                              SubcategoryRepository subcategoryRepository,
                              ProductRepository productRepository) {
        this.categoryRepository = categoryRepository;
        this.subcategoryRepository = subcategoryRepository;
        this.productRepository = productRepository;
    }

    /**
     * GET /api/categories
     * Fetch all categories along with their subcategories.
     */
    @GetMapping("/categories")
    public ResponseEntity<List<Category>> getAllCategories() {
        List<Category> categories = categoryRepository.findAll();
        return ResponseEntity.ok(categories);
    }

    /**
     * POST /api/admin/categories
     * Admin creates a new dynamic Category.
     */
    @PostMapping("/admin/categories")
    public ResponseEntity<Category> createCategory(@RequestBody Category category) {
        if (category.getCode() == null || category.getCode().trim().isEmpty()) {
            category.setCode(category.getName().toUpperCase().replaceAll("\\s+", "_"));
        }
        Category savedCategory = categoryRepository.save(category);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedCategory);
    }

    /**
     * DELETE /api/admin/categories/{id}
     * Admin deletes a Category.
     */
    @DeleteMapping("/admin/categories/{id}")
    public ResponseEntity<?> deleteCategory(@PathVariable Long id) {
        if (!categoryRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        long productCount = productRepository.countByCategoryId(id);
        if (productCount > 0) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("{\"message\": \"Cannot delete category because it contains " + productCount + " active product listings. Please delete or reassign those products first.\"}");
        }

        categoryRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * POST /api/admin/categories/{categoryId}/subcategories
     * Admin creates a new Subcategory under a Category.
     */
    @PostMapping("/admin/categories/{categoryId}/subcategories")
    public ResponseEntity<Subcategory> createSubcategory(
            @PathVariable Long categoryId,
            @RequestBody Subcategory subcategory) {
        
        return categoryRepository.findById(categoryId).map(category -> {
            subcategory.setCategory(category);
            if (subcategory.getCode() == null || subcategory.getCode().trim().isEmpty()) {
                subcategory.setCode(subcategory.getName().toUpperCase().replaceAll("\\s+", "_"));
            }
            Subcategory savedSub = subcategoryRepository.save(subcategory);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedSub);
        }).orElse(ResponseEntity.notFound().build());
    }

    /**
     * DELETE /api/admin/subcategories/{id}
     * Admin deletes a Subcategory.
     */
    @DeleteMapping("/admin/subcategories/{id}")
    public ResponseEntity<?> deleteSubcategory(@PathVariable Long id) {
        if (!subcategoryRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        long productCount = productRepository.countBySubcategoryId(id);
        if (productCount > 0) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("{\"message\": \"Cannot delete subcategory because it contains " + productCount + " active product listings. Please delete or reassign those products first.\"}");
        }

        subcategoryRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
