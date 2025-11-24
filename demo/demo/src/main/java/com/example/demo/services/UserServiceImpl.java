package com.example.demo.services;

import com.example.demo.entities.User;
import com.example.demo.repositories.UserRepository;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository repo) {
        this.userRepository = repo;
    }
    @Override
    public String signup(String username, String password) {
        Optional<User> existing = userRepository.findByUserName(username);
        if (existing.isPresent()) {
            return "User already exists";
        }

        User user = new User();
        user.setUserName(username);
        user.setPassword(hashPassword(password));
        user.setActive(true);

        userRepository.save(user);

        return "Signup successful";
    }

    @Override
    public String login(String username, String password) {
        Optional<User> existing = userRepository.findByUserName(username);
        if (existing.isEmpty()) {
            return "Invalid username or password";
        }

        User user = existing.get();

        if (!user.getPassword().equals(hashPassword(password))) {
            return "Invalid username or password";
        }

        if (!user.isActive()) {
            return "User is not active";
        }

        return "Login successful";
    }

    private String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hashed = md.digest(password.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : hashed) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (Exception e) {
            throw new RuntimeException("Error hashing password", e);
        }
    }
}
