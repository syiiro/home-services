package com.family.homeservice.user;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "app_users")
public class AppUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String username;

    @Column(nullable = false, length = 80)
    private String displayName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private HouseholdTitle householdTitle = HouseholdTitle.MEMBER;

    @Column(nullable = false)
    private String passwordHash;

    // True for admin-eligible family members (e.g., Father, Mother, builder)
    // who can step up into Admin Mode after re-authentication.
    @Column(nullable = false)
    private boolean adminEligible = false;

    @Column(nullable = false)
    private boolean active = true;

    @Column(nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    protected AppUser() {}

    public AppUser(String username, String displayName, HouseholdTitle householdTitle,
                   String passwordHash, boolean adminEligible) {
        this.username = username.trim().toLowerCase();
        this.displayName = displayName.trim();
        this.householdTitle = householdTitle;
        this.passwordHash = passwordHash;
        this.adminEligible = adminEligible;
        this.active = true;
        this.createdAt = Instant.now();
    }

    public Long getId() { return id; }
    public String getUsername() { return username; }
    public String getDisplayName() { return displayName; }
    public HouseholdTitle getHouseholdTitle() { return householdTitle; }
    public String getPasswordHash() { return passwordHash; }
    public boolean isAdminEligible() { return adminEligible; }
    public boolean isActive() { return active; }
    public Instant getCreatedAt() { return createdAt; }

    public void setDisplayName(String displayName) { this.displayName = displayName; }
    public void setHouseholdTitle(HouseholdTitle householdTitle) { this.householdTitle = householdTitle; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }
    public void setAdminEligible(boolean adminEligible) { this.adminEligible = adminEligible; }
    public void setActive(boolean active) { this.active = active; }
}