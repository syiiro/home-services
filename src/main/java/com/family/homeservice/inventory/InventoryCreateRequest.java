package com.family.homeservice.inventory;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public class InventoryCreateRequest {

    @NotBlank(message = "Item name is required.")
    @Size(max = 120, message = "Item name must be 120 characters or fewer.")
    private String name;

    @NotNull(message = "Please select a storage zone.")
    private StorageZone storageZone = StorageZone.FRIDGE;

    @Min(value = 0, message = "Quantity cannot be negative.")
    private int quantity = 1;

    @Size(max = 30, message = "Unit must be 30 characters or fewer.")
    private String unit;

    @Min(value = 0, message = "Low-stock threshold cannot be negative.")
    private int lowStockThreshold = 1;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate expiryDate;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public StorageZone getStorageZone() { return storageZone; }
    public void setStorageZone(StorageZone storageZone) { this.storageZone = storageZone; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }

    public int getLowStockThreshold() { return lowStockThreshold; }
    public void setLowStockThreshold(int lowStockThreshold) { this.lowStockThreshold = lowStockThreshold; }

    public LocalDate getExpiryDate() { return expiryDate; }
    public void setExpiryDate(LocalDate expiryDate) { this.expiryDate = expiryDate; }
}