package com.tambarilla.clubhouse.repository;

import com.tambarilla.clubhouse.entity.GymRegistration;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface GymRegistrationRepository extends JpaRepository<GymRegistration, Long> {
    // Counts how many active registrations exist for a slot in a month (Max 3 check)
    long countByGymSlotIdAndMonthYearAndStatus(Long gymSlotId, String monthYear, String status);
    // SELECT COUNT(*) 
    // FROM gym_registrations 
    // WHERE gym_slot_id = ? 
    //   AND month_year = ? 
    //   AND status = ?;


    List<GymRegistration> findByUserId(Long userId);
    // SELECT * 
    // FROM gym_registrations 
    // WHERE user_id = ?;

    // NEW 1: Check if Member (SELF) already has this slot in the same month
    boolean existsByGymSlotIdAndUserIdAndMonthYearAndStatusAndBeneficiaryType(
            Long gymSlotId, Long userId, String monthYear, String status, String beneficiaryType);

    //   SELECT 1 
    // FROM gym_registrations 
    // WHERE gym_slot_id = ? 
    //   AND user_id = ? 
    //   AND month_year = ? 
    //   AND status = ? 
    //   AND beneficiary_type = ? 
    // LIMIT 1;

    // NEW 2: Check if specific Family Member already has this slot in the same month
    boolean existsByGymSlotIdAndFamilyMemberIdAndMonthYearAndStatus(
            Long gymSlotId, Long familyMemberId, String monthYear, String status);

    //  SELECT 1 
    // FROM gym_registrations 
    // WHERE gym_slot_id = ? 
    //   AND family_member_id = ? 
    //   AND month_year = ? 
    //   AND status = ? 
    // LIMIT 1;

}
