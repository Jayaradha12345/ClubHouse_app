package com.tambarilla.clubhouse.service;

import com.tambarilla.clubhouse.entity.CommunityHallBooking;
import com.tambarilla.clubhouse.entity.GymRegistration;
import com.tambarilla.clubhouse.entity.User;
import com.tambarilla.clubhouse.repository.CommunityHallBookingRepository;
import com.tambarilla.clubhouse.repository.GymRegistrationRepository;
import com.tambarilla.clubhouse.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private CommunityHallBookingRepository hallRepo;

    @Autowired
    private GymRegistrationRepository gymRegRepo;

    // 1. View all 41 villa members
    public List<User> getAllUsers() {
        return userRepo.findAll();
    }

    // 2. Add new villa member
    public User addMember(User user) {
        return userRepo.save(user);
    }

    // 3. Delete villa member
    public void deleteMember(Long userId) {
        userRepo.deleteById(userId);
    }

    // 4. View all Hall bookings across all villas
    public List<CommunityHallBooking> getAllHallBookings() {
        return hallRepo.findAll();
    }

    // 5. View all Gym registrations across all villas
    public List<GymRegistration> getAllGymRegistrations() {
        return gymRegRepo.findAll();
    }
}
