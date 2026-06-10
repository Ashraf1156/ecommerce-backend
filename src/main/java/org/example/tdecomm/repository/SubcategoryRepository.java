package org.example.tdecomm.repository;

import org.example.tdecomm.model.Subcategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;

@Repository
public interface SubcategoryRepository extends JpaRepository<Subcategory, Long> {
    Optional<Subcategory> findByCodeAndCategory_Id(String code, Long categoryId);
    List<Subcategory> findByCategory_Id(Long categoryId);
}
