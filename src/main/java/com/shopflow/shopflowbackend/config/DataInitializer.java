package com.shopflow.shopflowbackend.config;

import com.shopflow.shopflowbackend.entity.User;
import com.shopflow.shopflowbackend.entity.enums.Role;
import com.shopflow.shopflowbackend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AdminProperties adminProperties;

    @Override
    public void run(String... args) {
        if (userRepository.existsByEmail(adminProperties.getEmail())) {
            log.info("Admin account already exists, skipping seed.");
            return;
        }

        User admin = User.builder()
                .name(adminProperties.getName())
                .username(adminProperties.getUsername())
                .email(adminProperties.getEmail())
                .password(passwordEncoder.encode(adminProperties.getPassword()))
                .role(Role.ADMIN)
                .build();

        userRepository.save(admin);
        log.info("Admin account created: {}", adminProperties.getEmail());
    }
}
