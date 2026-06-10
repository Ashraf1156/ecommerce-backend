package org.example.tdecomm.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false)
    private BigDecimal price;

    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    @ManyToOne
    @JoinColumn(name = "subcategory_id")
    private Subcategory subcategory;

    @Enumerated(EnumType.STRING)
    @Column(name = "device_condition", nullable = false)
    private DeviceCondition deviceCondition;

    @Column(name = "is_sold", nullable = false)
    private boolean sold = false;

    @Column(name = "sold_at")
    private LocalDateTime soldAt;

    @Column(name = "instagram_video_url", columnDefinition = "TEXT")
    private String instagramVideoUrl;

    @Column(name = "youtube_video_url", columnDefinition = "TEXT")
    private String youtubeVideoUrl;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @JoinColumn(name = "product_id")
    private List<ProductImage> images = new ArrayList<>();

    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    @PrimaryKeyJoinColumn
    private PhoneSpecification phoneSpecification;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        // 🌟 CRITICAL FIX: Ensure bidirectional assignment mapping handles the shared primary keys safely before execution handshakes
        if (this.phoneSpecification != null && this.id != null) {
            this.phoneSpecification.setProductId(this.id);
        }
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
        if (this.phoneSpecification != null && this.id != null) {
            this.phoneSpecification.setProductId(this.id);
        }
    }

    // Direct operation wrapper to safely control status transitions and times
    public void markAsSold(boolean isSold) {
        this.sold = isSold;
        this.soldAt = isSold ? LocalDateTime.now() : null;
    }

    // 🚀 UNIFIED HELPER METHOD: Call this inside your ProductServiceImpl when saving a new product!
    public void setPhoneSpecificationSafe(PhoneSpecification spec) {
        this.phoneSpecification = spec;
        if (spec != null && this.id != null) {
            spec.setProductId(this.id);
        }
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }

    public Subcategory getSubcategory() { return subcategory; }
    public void setSubcategory(Subcategory subcategory) { this.subcategory = subcategory; }

    public DeviceCondition getDeviceCondition() { return deviceCondition; }
    public void setDeviceCondition(DeviceCondition deviceCondition) { this.deviceCondition = deviceCondition; }

    public boolean isSold() { return sold; }
    public void setSold(boolean sold) { this.sold = sold; }

    public LocalDateTime getSoldAt() { return soldAt; }
    public void setSoldAt(LocalDateTime soldAt) { this.soldAt = soldAt; }

    public String getInstagramVideoUrl() { return instagramVideoUrl; }
    public void setInstagramVideoUrl(String instagramVideoUrl) { this.instagramVideoUrl = instagramVideoUrl; }

    public String getYoutubeVideoUrl() { return youtubeVideoUrl; }
    public void setYoutubeVideoUrl(String youtubeVideoUrl) { this.youtubeVideoUrl = youtubeVideoUrl; }

    public List<ProductImage> getImages() { return images; }
    public void setImages(List<ProductImage> images) { this.images = images; }

    public PhoneSpecification getPhoneSpecification() { return phoneSpecification; }
    public void setPhoneSpecification(PhoneSpecification phoneSpecification) { this.phoneSpecification = phoneSpecification; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
}