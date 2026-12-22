package com.tambarilla.clubhouse.controller;

import com.tambarilla.clubhouse.dto.GymRegistrationRequest;
import com.tambarilla.clubhouse.dto.GymSubscriptionRequest;
import com.tambarilla.clubhouse.entity.GymRegistration;
import com.tambarilla.clubhouse.entity.GymSlot;
import com.tambarilla.clubhouse.entity.GymSubscription;
import com.tambarilla.clubhouse.service.GymService;
import com.tambarilla.clubhouse.service.GymSubscriptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/gym")
public class GymController {

    @Autowired
    private GymService gymService;

    @Autowired
    private GymSubscriptionService gymSubscriptionService;

    // POST http://localhost:8080/api/gym/subscription/renew
    @PostMapping("/subscription/renew")
    public ResponseEntity<?> renewSubscription(@RequestBody GymSubscriptionRequest request) {
        try {
            GymSubscription subscription = gymSubscriptionService.renewSubscription(
                    request.getUserId(),
                    request.getStartMonthYear(),
                    request.getEndMonthYear()
            );
            return ResponseEntity.ok(subscription);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // GET http://localhost:8080/api/gym/subscription/status?userId=1
    @GetMapping("/subscription/status")
    public ResponseEntity<?> getSubscriptionStatus(@RequestParam Long userId) {
        try {
            Map<String, Object> status = gymSubscriptionService.getSubscriptionStatus(userId);
            return ResponseEntity.ok(status);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // GET http://localhost:8080/api/gym/subscription/history?userId=1
    // @GetMapping("/subscription/history")
    // public ResponseEntity<?> getSubscriptionHistory(@RequestParam Long userId) {
    //     try {
    //         List<GymSubscription> history = gymSubscriptionService.getSubscriptionHistory(userId);
    //         return ResponseEntity.ok(history);
    //     } catch (Exception e) {
    //         return ResponseEntity.badRequest().body(e.getMessage());
    //     }
    // }

    // GET http://localhost:8080/api/gym/slots
    @GetMapping("/slots")
    public ResponseEntity<?> getSlots() {
        try {
            List<GymSlot> slots = gymService.getAllSlots();
            return ResponseEntity.ok(slots);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // POST http://localhost:8080/api/gym/register
    @PostMapping("/register")
    public ResponseEntity<?> registerGymSlot(@RequestBody GymRegistrationRequest request) {
        try {
            GymRegistration reg = gymService.registerGymSlot(
                    request.getUserId(),
                    request.getGymSlotId(),
                    request.getBeneficiaryType(),
                    request.getFamilyMemberId(),
                    request.getMonthYear()
            );
            return ResponseEntity.ok(reg);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // GET http://localhost:8080/api/gym/my-registrations?userId=1
    @GetMapping("/my-registrations")
    public ResponseEntity<?> getMyRegistrations(@RequestParam Long userId) {
        try {
            List<GymRegistration> list = gymService.getUserRegistrations(userId);
            return ResponseEntity.ok(list);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // PUT http://localhost:8080/api/gym/cancel/{id}
    @PutMapping("/cancel/{id}")
    public ResponseEntity<?> cancelRegistration(@PathVariable Long id) {
        try {
            GymRegistration reg = gymService.cancelRegistration(id);
            return ResponseEntity.ok(reg);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
