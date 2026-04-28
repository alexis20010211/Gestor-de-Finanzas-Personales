package com.finantrack.backend.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import com.finantrack.backend.repository.UserRepository;

/**
 * Provides the UserDetailsService bean used by Spring Security
 * to load users from the database during authentication.
 */
@Configuration
public class ApplicationConfig {

    private final UserRepository userRepository;

    // CONSTRUCTOR MANUAL (reemplaza a Lombok)
    public ApplicationConfig(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Bean
    public UserDetailsService userDetailsService() {
        return username -> userRepository.findByEmail(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));
    }
}