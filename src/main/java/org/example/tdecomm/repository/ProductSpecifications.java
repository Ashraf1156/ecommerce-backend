package org.example.tdecomm.repository;

import org.example.tdecomm.model.Product;
import org.example.tdecomm.model.Category;
import org.example.tdecomm.model.DeviceCondition;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ProductSpecifications {

    /**
     * Public Facing Filter: Enforces the strict 3-day visibility rule for sold phones
     * while allowing users to filter by category, brand, condition, and price.
     */
    public static Specification<Product> getPublicCatalogProducts(
            String categoryCode, String subcategoryCode, String brand, DeviceCondition condition, BigDecimal maxPrice) {

        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            // Rule 1: The 3-Day Temporal Window for Sold Items
            LocalDateTime threeDaysAgo = LocalDateTime.now().minusDays(3);

            Predicate isAvailable = cb.equal(root.get("sold"), false);
            Predicate soldRecently = cb.and(
                    cb.equal(root.get("sold"), true),
                    cb.greaterThanOrEqualTo(root.get("soldAt"), threeDaysAgo)
            );

            // Formula logic: (is_sold = false OR (is_sold = true AND sold_at >= 3 days ago))
            predicates.add(cb.or(isAvailable, soldRecently));

            // Rule 2: Optional Frontend Filters (Category Code)
            if (categoryCode != null && !categoryCode.trim().isEmpty()) {
                predicates.add(cb.equal(root.get("category").get("code"), categoryCode.trim()));
            }

            // Rule 2.5: Optional Frontend Filters (Subcategory Code)
            if (subcategoryCode != null && !subcategoryCode.trim().isEmpty()) {
                predicates.add(cb.equal(root.get("subcategory").get("code"), subcategoryCode.trim()));
            }

            // Rule 3: Deep Join Filter for Phone Brand (inside phone_specifications table)
            if (brand != null && !brand.trim().isEmpty()) {
                Join<Object, Object> phoneSpecJoin = root.join("phoneSpecification");
                predicates.add(cb.equal(cb.lower(phoneSpecJoin.get("brand")), brand.toLowerCase().trim()));
            }

            // Rule 4: Optional Condition Filter
            if (condition != null) {
                predicates.add(cb.equal(root.get("deviceCondition"), condition));
            }

            // Rule 5: Optional Price Boundary Filter
            if (maxPrice != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("price"), maxPrice));
            }

            // Sort products dynamically by newest creation date first
            query.orderBy(cb.desc(root.get("createdAt")));

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }

    /**
     * Admin Panel Filter: Allows the business owner to view everything,
     * but toggle between active inventory and their historical SOLD records.
     */
    public static Specification<Product> getAdminInventory(Boolean showOnlySold) {
        return (root, query, cb) -> {
            query.orderBy(cb.desc(root.get("createdAt")));

            if (showOnlySold != null) {
                return cb.equal(root.get("sold"), showOnlySold);
            }
            return cb.conjunction(); // Returns everything if no toggle constraint is selected
        };
    }
}