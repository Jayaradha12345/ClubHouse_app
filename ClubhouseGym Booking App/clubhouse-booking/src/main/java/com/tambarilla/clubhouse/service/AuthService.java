package com.tambarilla.clubhouse.service;

import com.tambarilla.clubhouse.entity.User;
import com.tambarilla.clubhouse.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
// is a container object that may or may not contain a non-null value.

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    // 1. User Login
    public User login(String email, String password) {
        Optional<User> optionalUser = userRepository.findByEmail(email);

        if (!optionalUser.isPresent()) {
            throw new RuntimeException("User not found with email: " + email);
        }

        User user = optionalUser.get();

        if (!user.getPassword().equals(password)) {
            throw new RuntimeException("Incorrect password. Please try again.");
        }

        return user;
    }

    // 2. Get User by ID
    public User getUserById(Long userId) {
        Optional<User> optionalUser = userRepository.findById(userId);

        if (!optionalUser.isPresent()) {
            throw new RuntimeException("User not found with ID: " + userId);
        }

        return optionalUser.get();
    }
}
