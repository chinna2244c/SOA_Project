package com.klu.userservice.config;

import com.klu.userservice.entity.Role;
import com.klu.userservice.entity.User;
import com.klu.userservice.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        // Seed ADMIN if not present
        if (!userRepository.existsByEmail("admin@movie.com")) {
            User admin = new User();
            admin.setName("System Admin");
            admin.setEmail("admin@movie.com");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setPhone("9998887770");
            admin.setRole(Role.ROLE_ADMIN);
            admin.setActive(true);
            userRepository.save(admin);
        }

        // Seed MANAGER if not present
        if (!userRepository.existsByEmail("manager@movie.com")) {
            User manager = new User();
            manager.setName("Cinema Manager");
            manager.setEmail("manager@movie.com");
            manager.setPassword(passwordEncoder.encode("manager123"));
            manager.setPhone("9998887771");
            manager.setRole(Role.ROLE_MANAGER);
            manager.setActive(true);
            userRepository.save(manager);
        }

        // Seed USER if not present
        if (!userRepository.existsByEmail("user@movie.com")) {
            User user = new User();
            user.setName("Movie Customer");
            user.setEmail("user@movie.com");
            user.setPassword(passwordEncoder.encode("user123"));
            user.setPhone("9998887772");
            user.setRole(Role.ROLE_USER);
            user.setActive(true);
            userRepository.save(user);
        }
    }
}
