package org.example.tdecomm.model;

import jakarta.persistence.*;

@Entity
@Table(name = "phone_specifications")
public class PhoneSpecification {

    @Id
    @Column(name = "product_id")
    private Long productId;

    @Column(nullable = false)
    private String brand;            // e.g., Apple, Samsung, OnePlus

    @Column(name = "model_name", nullable = false)
    private String modelName;        // e.g., iPhone 13 Pro, Galaxy S24

    @Column(name = "storage_capacity", nullable = false)
    private String storageCapacity;   // e.g., 128GB, 256GB, 512GB

    @Column(nullable = false)
    private String color;            // e.g., Sierra Blue, Midnight Black

    // Constructors
    public PhoneSpecification() {}

    // Getters and Setters
    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public String getModelName() { return modelName; }
    public void setModelName(String modelName) { this.modelName = modelName; }

    public String getStorageCapacity() { return storageCapacity; }
    public void setStorageCapacity(String storageCapacity) { this.storageCapacity = storageCapacity; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }
}