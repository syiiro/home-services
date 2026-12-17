package com.family.homeservice.inventory;

import jakarta.persistence.*;
import java.time.Instant;
import java.time.LocalDate;

@Entity
@Table(name = "inventory_items")
public class InventoryItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private StorageZone storageZone = StorageZone.PANTRY;

    @Column(nullable = false)
    private int quantity = 0;

    @Column(length = 30)
    private String unit;

    @Column(nullable = false)
    private int lowStockThreshold = 1;

    // Optional — primarily used for Fridge/Freezer perishables
    private LocalDate expiryDate;

    // Future-proof flexible metadata (e.g., brand, supplier, batch) without schema churn
    @Column(columnDefinition = "TEXT")
    private String extraAttributesJson;

    @Column(nullable = false, length = 50)
    private String updatedByUsername;

    @Column(nullable = false)
    private Instant updatedAt = Instant.now();

    protected InventoryItem() {}

    public InventoryItem(String name, StorageZone storageZone, int quantity, String unit,
                         int lowStockThreshold, LocalDate expiryDate, String updatedByUsername) {
        this.name = name.trim();
        this.storageZone = storageZone;
        this.quantity = Math.max(0, quantity);
        this.unit = (unit == null) ? "" : unit.trim();
        this.lowStockThreshold = Math.max(0, lowStockThreshold);
        this.expiryDate = expiryDate;
        this.updatedByUsername = updatedByUsername;
        this.updatedAt = Instant.now();
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public StorageZone getStorageZone() { return storageZone; }
    public int getQuantity() { return quantity; }
    public String getUnit() { return unit; }
    public int getLowStockThreshold() { return lowStockThreshold; }
    public LocalDate getExpiryDate() { return expiryDate; }
    public String getExtraAttributesJson() { return extraAttributesJson; }
    public String getUpdatedByUsername() { return updatedByUsername; }
    public Instant getUpdatedAt() { return updatedAt; }

    public void adjustQuantity(int delta, String actorUsername) {
        this.quantity = Math.max(0, this.quantity + delta);
        this.updatedByUsername = actorUsername;
        this.updatedAt = Instant.now();
    }

    public boolean isLowStock() {
        return this.quantity <= this.lowStockThreshold;
    }

    public boolean isExpiringSoon() {
        return expiryDate != null && !expiryDate.isAfter(LocalDate.now().plusDays(3));
    }

    public void setExtraAttributesJson(String extraAttributesJson) {
        this.extraAttributesJson = extraAttributesJson;
        this.updatedAt = Instant.now();
    }
}