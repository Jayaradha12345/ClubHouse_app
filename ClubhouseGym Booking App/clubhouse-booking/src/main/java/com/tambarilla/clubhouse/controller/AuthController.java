package com.tambarilla.clubhouse.controller;

import com.tambarilla.clubhouse.dto.LoginRequest;
import com.tambarilla.clubhouse.entity.User;
import com.tambarilla.clubhouse.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    // POST http://localhost:8080/api/auth/login
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        try {
            User user = authService.login(request.getEmail(), request.getPassword());
            return ResponseEntity.ok(user);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    // GET http://localhost:8080/api/auth/user/{id}
    // @GetMapping("/user/{id}")
    // public ResponseEntity<?> getUserProfile(@PathVariable Long id) {
    //     try {
    //         User user = authService.getUserById(id);
    //         return ResponseEntity.ok(user);
    //     } catch (Exception e) {
    //         return ResponseEntity.badRequest().body(e.getMessage());
    //     }
    // }
}
