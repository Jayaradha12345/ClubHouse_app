package com.tambarilla.clubhouse.controller;

import com.tambarilla.clubhouse.entity.CommunityHallBooking;
import com.tambarilla.clubhouse.entity.GymRegistration;
import com.tambarilla.clubhouse.entity.User;
import com.tambarilla.clubhouse.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    // GET http://localhost:8080/api/admin/members
    @GetMapping("/members")
    public ResponseEntity<?> getAllMembers() {
        try {
            List<User> users = adminService.getAllUsers();
            return ResponseEntity.ok(users);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // POST http://localhost:8080/api/admin/members
    @PostMapping("/members")
    public ResponseEntity<?> addMember(@RequestBody User user) {
        try {
            User newUser = adminService.addMember(user);
            return ResponseEntity.ok(newUser);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // DELETE http://localhost:8080/api/admin/members/{id}
    @DeleteMapping("/members/{id}")
    public ResponseEntity<?> deleteMember(@PathVariable Long id) {
        try {
            adminService.deleteMember(id);
            return ResponseEntity.ok("Member removed successfully.");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // GET http://localhost:8080/api/admin/hall-bookings
    @GetMapping("/hall-bookings")
    public ResponseEntity<?> getAllHallBookings() {
        try {
            List<CommunityHallBooking> bookings = adminService.getAllHallBookings();
            return ResponseEntity.ok(bookings);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // GET http://localhost:8080/api/admin/gym-registrations
    @GetMapping("/gym-registrations")
    public ResponseEntity<?> getAllGymRegistrations() {
        try {
            List<GymRegistration> registrations = adminService.getAllGymRegistrations();
            return ResponseEntity.ok(registrations);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
