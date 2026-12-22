package com.tambarilla.clubhouse.repository;

import com.tambarilla.clubhouse.entity.GymSubscription;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface GymSubscriptionRepository extends JpaRepository<GymSubscription, Long> {

    // Find the latest active subscription for a member
    Optional<GymSubscription> findTopByUserIdAndStatusOrderByEndMonthYearDesc(Long userId, String status);
    // SELECT * FROM gym_subscriptions
    // WHERE user_id = ? AND status = ?
    // ORDER BY end_month_year DESC
    // LIMIT 1;

    // Find all subscriptions for a member (history)
    List<GymSubscription> findByUserIdOrderByRenewedAtDesc(Long userId);
    // SELECT * FROM gym_subscriptions
    // WHERE user_id = ?
    // ORDER BY renewed_at DESC;
}
