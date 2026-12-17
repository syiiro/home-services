package com.family.homeservice.security;

import com.family.homeservice.user.AppUser;
import com.family.homeservice.user.HouseholdTitle;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

public class FamilyUserDetails implements UserDetails {

    private final Long userId;
    private final String username;
    private final String displayName;
    private final HouseholdTitle householdTitle;
    private final String passwordHash;
    private final boolean adminEligible;
    private final boolean active;

    public FamilyUserDetails(AppUser user) {
        this.userId = user.getId();
        this.username = user.getUsername();
        this.displayName = user.getDisplayName();
        this.householdTitle = user.getHouseholdTitle();
        this.passwordHash = user.getPasswordHash();
        this.adminEligible = user.isAdminEligible();
        this.active = user.isActive();
    }

    public Long getUserId() { return userId; }
    public String getDisplayName() { return displayName; }
    public HouseholdTitle getHouseholdTitle() { return householdTitle; }
    public boolean isAdminEligible() { return adminEligible; }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_MEMBER"));
    }

    public String getPasswordHash() { return passwordHash; }

    @Override
    public String getPassword() { return passwordHash; }

    @Override
    public String getUsername() { return username; }

    @Override
    public boolean isAccountNonExpired() { return active; }

    @Override
    public boolean isAccountNonLocked() { return active; }

    @Override
    public boolean isCredentialsNonExpired() { return active; }

    @Override
    public boolean isEnabled() { return active; }
}