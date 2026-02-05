package com.retail.inventory.service;

import com.retail.inventory.model.User;
import com.retail.inventory.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public User login(String username, String password) {
        log.debug("Attempting login for user: {}", username);
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Invalid username or password"));

        if (!passwordEncoder.matches(password, user.getPassword())) {
            log.warn("Password mismatch for user: {}", username);
            throw new RuntimeException("Invalid username or password");
        }

        log.info("User logged in successfully: {}", username);
        return user;
    }
}
