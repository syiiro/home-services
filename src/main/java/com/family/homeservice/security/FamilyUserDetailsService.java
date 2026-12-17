package com.family.homeservice.security;

import com.family.homeservice.user.AppUserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class FamilyUserDetailsService implements UserDetailsService {

    private final AppUserRepository userRepository;

    public FamilyUserDetailsService(AppUserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByUsernameIgnoreCase(username.trim())
                .map(FamilyUserDetails::new)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
    }
}