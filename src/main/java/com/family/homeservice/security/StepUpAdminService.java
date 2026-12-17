package com.family.homeservice.security;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;

@Service
public class StepUpAdminService {

    private static final String SESSION_UNLOCK_UNTIL = "STEP_UP_ADMIN_UNLOCKED_UNTIL";

    private final PasswordEncoder passwordEncoder;
    private final Duration stepUpDuration;

    public StepUpAdminService(
            PasswordEncoder passwordEncoder,
            @Value("${app.step-up.duration-minutes:15}") long durationMinutes) {
        this.passwordEncoder = passwordEncoder;
        this.stepUpDuration = Duration.ofMinutes(Math.max(1, durationMinutes));
    }

    public boolean isAdminModeActive(FamilyUserDetails user, HttpSession session) {
        if (user == null || !user.isAdminEligible() || session == null) {
            return false;
        }
        Object raw = session.getAttribute(SESSION_UNLOCK_UNTIL);
        if (!(raw instanceof Instant until)) {
            return false;
        }
        if (Instant.now().isAfter(until)) {
            session.removeAttribute(SESSION_UNLOCK_UNTIL);
            return false;
        }
        return true;
    }

    public boolean tryUnlockAdminMode(FamilyUserDetails user, String rawPassword, HttpSession session) {
        if (user == null || !user.isAdminEligible() || session == null) {
            return false;
        }
        if (rawPassword == null || rawPassword.isBlank()) {
            return false;
        }
        if (!passwordEncoder.matches(rawPassword, user.getPasswordHash())) {
            return false;
        }
        session.setAttribute(SESSION_UNLOCK_UNTIL, Instant.now().plus(stepUpDuration));
        return true;
    }

    public void lockAdminMode(HttpSession session) {
        if (session != null) {
            session.removeAttribute(SESSION_UNLOCK_UNTIL);
        }
    }
}