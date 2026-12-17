package com.family.homeservice.user;

public enum HouseholdTitle {
    FATHER("Father"),
    MOTHER("Mother"),
    SIBLING("Sibling"),
    MEMBER("Family Member");

    private final String label;

    HouseholdTitle(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}