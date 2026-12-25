package com.ecommerce.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.ecommerce.dao.UserRepository;
import com.ecommerce.model.Role;
import com.ecommerce.model.User;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@RequiredArgsConstructor
public class AdminSeeder implements CommandLineRunner{

    private final UserRepository userRepo;
    
    private final PasswordEncoder passwordEncoder;

    @Value("${app.admin.email}")
    private String adminEmail;

    @Value("${app.admin.password}")
    private String adminPassword;

	@Override
	public void run(String... args) throws Exception {
		String email = adminEmail.trim().toLowerCase();

        if (userRepo.existsByEmail(email)) {
            log.info("Admin user already exists, skipping seed");
            return;
        }

        User admin = User.builder()
                .firstName("System")
                .lastName("Admin")
                .email(email)
                .phone("8919977314")
                .password(passwordEncoder.encode(adminPassword))
                .enabled(true)
                .role(Role.ADMIN)
                .build();

        userRepo.save(admin);
        log.info("Default admin user created: {}", email);
    }
}