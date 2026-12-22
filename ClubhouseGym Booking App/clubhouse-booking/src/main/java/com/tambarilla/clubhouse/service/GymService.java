package com.tambarilla.clubhouse.service;

import com.tambarilla.clubhouse.entity.FamilyMember;
import com.tambarilla.clubhouse.entity.GymRegistration;
import com.tambarilla.clubhouse.entity.GymSlot;
import com.tambarilla.clubhouse.entity.User;
import com.tambarilla.clubhouse.repository.FamilyMemberRepository;
import com.tambarilla.clubhouse.repository.GymRegistrationRepository;
import com.tambarilla.clubhouse.repository.GymSlotRepository;
import com.tambarilla.clubhouse.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class GymService {

    @Autowired
    private GymSlotRepository gymSlotRepo;

    @Autowired
    private GymRegistrationRepository gymRegRepo;

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private FamilyMemberRepository familyRepo;

    @Autowired
    private GymSubscriptionService gymSubscriptionService;

    // 1. Get all predefined gym slots
    public List<GymSlot> getAllSlots() {
        return gymSlotRepo.findAll();
    }

    // 2. Register monthly gym slot (Subscription, 1-Slot limit, and Max 3 capacity check)
    public GymRegistration registerGymSlot(Long userId, Long slotId, String beneficiaryType, Long familyMemberId, String monthYear) {
        Optional<User> optionalUser = userRepo.findById(userId);
        if (!optionalUser.isPresent()) {
            throw new RuntimeException("User not found with ID: " + userId);
        }
        User user = optionalUser.get();

        Optional<GymSlot> optionalSlot = gymSlotRepo.findById(slotId);
        if (!optionalSlot.isPresent()) {
            throw new RuntimeException("Gym slot not found with ID: " + slotId);
        }
        GymSlot slot = optionalSlot.get();

        // Rule 0: Subscription Check (Must have active subscription covering this month)
        if (!gymSubscriptionService.hasActiveSubscriptionForMonth(userId, monthYear)) {
            throw new RuntimeException("No active gym subscription for " + monthYear + ". Please renew your gym subscription first.");
        }

        // Rule 1: Capacity Check (Max 3 people per slot per month)
        long currentCount = gymRegRepo.countByGymSlotIdAndMonthYearAndStatus(slotId, monthYear, "CONFIRMED");
        if (currentCount >= 3) {
            throw new RuntimeException("Slot is FULL (Max 3 people already registered) for " + monthYear);
        }

        // Rule 2: Beneficiary & Per-Slot Duplicate Booking Prevention
        FamilyMember familyMember = null;
        if ("FAMILY".equalsIgnoreCase(beneficiaryType)) {
            if (familyMemberId == null) {
                throw new RuntimeException("Family member ID is required for FAMILY registration.");
            }

            Optional<FamilyMember> optionalFamily = familyRepo.findById(familyMemberId);
            if (!optionalFamily.isPresent()) {
                throw new RuntimeException("Family member not found with ID: " + familyMemberId);
            }

            familyMember = optionalFamily.get();

            // Verify family member belongs to this villa member
            if (!familyMember.getUser().getId().equals(userId)) {
                throw new RuntimeException("This family member does not belong to your villa account.");
            }

            // Check if this family member already registered for THIS SPECIFIC SLOT in that month
            boolean isFamilyAlreadyBookedForSlot = gymRegRepo.existsByGymSlotIdAndFamilyMemberIdAndMonthYearAndStatus(
                    slotId, familyMemberId, monthYear, "CONFIRMED"
            );
            if (isFamilyAlreadyBookedForSlot) {
                throw new RuntimeException("Family member '" + familyMember.getFullName() + "' is already registered for this slot in " + monthYear);
            }
        } else {
            beneficiaryType = "SELF";

            // Check if Member (SELF) already registered for THIS SPECIFIC SLOT in that month
            boolean isSelfAlreadyBookedForSlot = gymRegRepo.existsByGymSlotIdAndUserIdAndMonthYearAndStatusAndBeneficiaryType(
                    slotId, userId, monthYear, "CONFIRMED", "SELF"
            );
            if (isSelfAlreadyBookedForSlot) {
                throw new RuntimeException("You (Self) are already registered for this slot in " + monthYear);
            }
        }

        // Save and return confirmed registration
        GymRegistration reg = new GymRegistration();
        reg.setUser(user);
        reg.setGymSlot(slot);
        reg.setBeneficiaryType(beneficiaryType);
        reg.setFamilyMember(familyMember);
        reg.setMonthYear(monthYear);
        reg.setStatus("CONFIRMED");

        return gymRegRepo.save(reg);
    }

    // 3. Get user registrations
    public List<GymRegistration> getUserRegistrations(Long userId) {
        return gymRegRepo.findByUserId(userId);
    }

    // 4. Cancel gym registration
    public GymRegistration cancelRegistration(Long regId) {
        Optional<GymRegistration> optionalReg = gymRegRepo.findById(regId);
        if (!optionalReg.isPresent()) {
            throw new RuntimeException("Registration not found with ID: " + regId);
        }

        GymRegistration reg = optionalReg.get();
        reg.setStatus("CANCELLED");
        return gymRegRepo.save(reg);
    }
}
