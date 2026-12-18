package my.homehub.config;

import my.homehub.user.AppUser;
import my.homehub.user.AppUserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class SeedUsersRunner implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(SeedUsersRunner.class);

    private final AppUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.seed.admin-user:admin}")
    private String adminUser;

    @Value("${app.seed.admin-pass:}")
    private String adminPass;

    @Value("${app.seed.member1-user:member1}")
    private String member1User;

    @Value("${app.seed.member1-pass:}")
    private String member1Pass;

    @Value("${app.seed.member2-user:member2}")
    private String member2User;

    @Value("${app.seed.member2-pass:}")
    private String member2Pass;

    public SeedUsersRunner(AppUserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (userRepository.count() > 0) {
            return;
        }
        int created = 0;
        created += seedIfPresent(adminUser, adminPass, "Household Admin", "ROLE_ADMIN");
        created += seedIfPresent(member1User, member1Pass, "Member 1", "ROLE_MEMBER");
        created += seedIfPresent(member2User, member2Pass, "Member 2", "ROLE_MEMBER");

        if (created == 0) {
            log.warn("No seed accounts created because SEED_*_PASS env vars were empty. Set them in .env for first boot.");
        } else {
            log.info("Seeded {} initial household account(s).", created);
        }
    }

    private int seedIfPresent(String username, String rawPassword, String displayName, String role) {
        if (username == null || username.isBlank() || rawPassword == null || rawPassword.isBlank()) {
            return 0;
        }
        String normalized = username.trim();
        if (userRepository.findByUsername(normalized).isPresent()) {
            return 0;
        }
        AppUser user = new AppUser(normalized, displayName, passwordEncoder.encode(rawPassword), role);
        userRepository.save(user);
        return 1;
    }
}