package org.example.tdecomm.controller;

import org.example.tdecomm.model.HeroImage;
import org.example.tdecomm.repository.HeroImageRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class HeroImageController {

    private final HeroImageRepository heroImageRepository;

    public HeroImageController(HeroImageRepository heroImageRepository) {
        this.heroImageRepository = heroImageRepository;
    }

    /**
     * GET /api/hero-images
     * Fetch all uploaded hero banner images (Public).
     */
    @GetMapping("/hero-images")
    public ResponseEntity<List<HeroImage>> getAllHeroImages() {
        List<HeroImage> images = heroImageRepository.findAll();
        return ResponseEntity.ok(images);
    }

    /**
     * POST /api/admin/hero-images
     * Create/Upload a new hero image (Admin).
     */
    @PostMapping("/admin/hero-images")
    public ResponseEntity<HeroImage> createHeroImage(@RequestBody HeroImage heroImage) {
        HeroImage savedImage = heroImageRepository.save(heroImage);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedImage);
    }

    /**
     * DELETE /api/admin/hero-images/{id}
     * Delete a hero image (Admin).
     */
    @DeleteMapping("/admin/hero-images/{id}")
    public ResponseEntity<Void> deleteHeroImage(@PathVariable Long id) {
        if (!heroImageRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        heroImageRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
