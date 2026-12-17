package com.family.homeservice.inventory;

public enum StorageZone {
    FRIDGE("Fridge"),
    FREEZER("Freezer"),
    PANTRY("Pantry"),
    STOREROOM("Storeroom");

    private final String label;

    StorageZone(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}