package org.example.tdecomm.repository;

import org.example.tdecomm.model.HeroImage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HeroImageRepository extends JpaRepository<HeroImage, Long> {
}
