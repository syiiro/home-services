package com.family.homeservice.user;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class FamilyUserService {

    private final AppUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public FamilyUserService(AppUserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional(readOnly = true)
    public List<AppUser> listUsers() {
        return userRepository.findAll();
    }

    @Transactional
    public AppUser createFamilyMember(CreateFamilyUserRequest req) {
        String normalizedUsername = req.getUsername().trim().toLowerCase();
        if (userRepository.existsByUsernameIgnoreCase(normalizedUsername)) {
            throw new IllegalArgumentException("Username '" + normalizedUsername + "' already exists.");
        }
        AppUser user = new AppUser(
                normalizedUsername,
                req.getDisplayName(),
                req.getHouseholdTitle(),
                passwordEncoder.encode(req.getRawPassword()),
                req.isAdminEligible()
        );
        return userRepository.save(user);
    }
}