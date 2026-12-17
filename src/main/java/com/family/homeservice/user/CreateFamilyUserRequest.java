package com.family.homeservice.user;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class CreateFamilyUserRequest {

    @NotBlank(message = "Username is required.")
    @Size(min = 3, max = 50, message = "Username must be between 3 and 50 characters.")
    private String username;

    @NotBlank(message = "Display name is required.")
    @Size(max = 80, message = "Display name must be 80 characters or fewer.")
    private String displayName;

    @NotNull(message = "Household title is required.")
    private HouseholdTitle householdTitle = HouseholdTitle.SIBLING;

    @NotBlank(message = "Initial password is required.")
    @Size(min = 8, max = 100, message = "Password must be at least 8 characters.")
    private String rawPassword;

    private boolean adminEligible = false;

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getDisplayName() { return displayName; }
    public void setDisplayName(String displayName) { this.displayName = displayName; }

    public HouseholdTitle getHouseholdTitle() { return householdTitle; }
    public void setHouseholdTitle(HouseholdTitle householdTitle) { this.householdTitle = householdTitle; }

    public String getRawPassword() { return rawPassword; }
    public void setRawPassword(String rawPassword) { this.rawPassword = rawPassword; }

    public boolean isAdminEligible() { return adminEligible; }
    public void setAdminEligible(boolean adminEligible) { this.adminEligible = adminEligible; }
}