package com.tambarilla.clubhouse.service;

import com.tambarilla.clubhouse.entity.GymSubscription;
import com.tambarilla.clubhouse.entity.User;
import com.tambarilla.clubhouse.repository.GymSubscriptionRepository;
import com.tambarilla.clubhouse.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class GymSubscriptionService {

    @Autowired
    private GymSubscriptionRepository gymSubRepo;

    @Autowired
    private UserRepository userRepo;

    // 1. Renew / Subscribe to Gym
    public GymSubscription renewSubscription(Long userId, String startMonthYear, String endMonthYear) {
        Optional<User> optionalUser = userRepo.findById(userId);
        if (!optionalUser.isPresent()) {
            throw new RuntimeException("User not found with ID: " + userId);
        }
        User user = optionalUser.get();

        if (endMonthYear == null || endMonthYear.trim().isEmpty()) {
            throw new RuntimeException("End month (endMonthYear) is required (e.g. '2026-12').");
        }

        // Default startMonthYear to current month if not provided
        if (startMonthYear == null || startMonthYear.trim().isEmpty()) {
            startMonthYear = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM"));
        }

        if (endMonthYear.compareTo(startMonthYear) < 0) {
            throw new RuntimeException("End month (" + endMonthYear + ") cannot be before start month (" + startMonthYear + ").");
        }

        // Check if there's an existing ACTIVE subscription
        Optional<GymSubscription> activeSubOpt = gymSubRepo.findTopByUserIdAndStatusOrderByEndMonthYearDesc(userId, "ACTIVE");

        GymSubscription subscription;
        if (activeSubOpt.isPresent()) {
            subscription = activeSubOpt.get();
            // Extend the endMonthYear if the new one is further out
            if (endMonthYear.compareTo(subscription.getEndMonthYear()) > 0) {
                subscription.setEndMonthYear(endMonthYear);
            }
            subscription.setStatus("ACTIVE");
            subscription.setRenewedAt(java.time.LocalDateTime.now());
        } else {
            subscription = new GymSubscription(user, startMonthYear, endMonthYear, "ACTIVE");
        }

        return gymSubRepo.save(subscription);
    }

    // 2. Get current subscription status for a user
    public Map<String, Object> getSubscriptionStatus(Long userId) {
        Optional<User> optionalUser = userRepo.findById(userId);
        if (!optionalUser.isPresent()) {
            throw new RuntimeException("User not found with ID: " + userId);
        }
        User user = optionalUser.get();

        String currentMonth = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM"));
        Optional<GymSubscription> activeSubOpt = gymSubRepo.findTopByUserIdAndStatusOrderByEndMonthYearDesc(userId, "ACTIVE");

        Map<String, Object> response = new HashMap<>();
        response.put("userId", user.getId());
        response.put("villaNo", user.getVillaNo());
        response.put("fullName", user.getFullName());

        if (activeSubOpt.isPresent()) {
            GymSubscription sub = activeSubOpt.get();
            boolean isCurrentActive = sub.getEndMonthYear().compareTo(currentMonth) >= 0;
            response.put("hasSubscription", true);
            response.put("subscriptionId", sub.getId());
            response.put("startMonthYear", sub.getStartMonthYear());
            response.put("endMonthYear", sub.getEndMonthYear());
            response.put("status", sub.getStatus());
            response.put("isActiveForCurrentMonth", isCurrentActive);
            response.put("renewedAt", sub.getRenewedAt());
        } else {
            response.put("hasSubscription", false);
            response.put("status", "INACTIVE");
            response.put("isActiveForCurrentMonth", false);
            response.put("message", "No active gym subscription found.");
        }

        return response;
    }

    // 3. Get all subscription history
    public List<GymSubscription> getSubscriptionHistory(Long userId) {
        return gymSubRepo.findByUserIdOrderByRenewedAtDesc(userId);
    }

    // 4. Verify whether a user has active subscription for a target month
    public boolean hasActiveSubscriptionForMonth(Long userId, String targetMonthYear) {
        Optional<GymSubscription> activeSubOpt = gymSubRepo.findTopByUserIdAndStatusOrderByEndMonthYearDesc(userId, "ACTIVE");
        if (!activeSubOpt.isPresent()) {
            return false;
        }

        GymSubscription sub = activeSubOpt.get();
        // Check if targetMonthYear is within [startMonthYear, endMonthYear]
        return sub.getStartMonthYear().compareTo(targetMonthYear) <= 0 &&
               sub.getEndMonthYear().compareTo(targetMonthYear) >= 0;
    }
}
