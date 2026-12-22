package com.tambarilla.clubhouse.service;

import com.tambarilla.clubhouse.entity.CommunityHallBooking;
import com.tambarilla.clubhouse.entity.User;
import com.tambarilla.clubhouse.repository.CommunityHallBookingRepository;
import com.tambarilla.clubhouse.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Service
public class CommunityHallService {

    @Autowired
    private CommunityHallBookingRepository hallRepo;

    @Autowired
    private UserRepository userRepo;

    // 1. Book Community Hall with Overlap Check
    public CommunityHallBooking bookHall(Long userId, LocalDate date, LocalTime startTime, LocalTime endTime, String purpose) {
        Optional<User> optionalUser = userRepo.findById(userId);

        if (!optionalUser.isPresent()) {
            throw new RuntimeException("User not found with ID: " + userId);
        }

        User user = optionalUser.get();

        // Rule 1: End time must be after start time
        if (!endTime.isAfter(startTime)) {
            throw new RuntimeException("End time must be after start time.");
        }

        // Rule 2: Check for overlapping bookings on the same date
        List<CommunityHallBooking> overlaps = hallRepo.findOverlappingBookings(date, startTime, endTime);
        if (overlaps.size() > 0) {
            throw new RuntimeException("This time slot is already booked on " + date + ". Please choose another time.");
        }

        // Save and return confirmed booking
        CommunityHallBooking booking = new CommunityHallBooking(user, date, startTime, endTime, purpose);
        return hallRepo.save(booking);
    }

    // 2. Get bookings for a user
    public List<CommunityHallBooking> getUserBookings(Long userId) {
        return hallRepo.findByUserId(userId);
    }

    // 3. Cancel booking
    public CommunityHallBooking cancelBooking(Long bookingId) {
        Optional<CommunityHallBooking> optionalBooking = hallRepo.findById(bookingId);

        if (!optionalBooking.isPresent()) {
            throw new RuntimeException("Booking not found with ID: " + bookingId);
        }

        CommunityHallBooking booking = optionalBooking.get();
        booking.setStatus("CANCELLED");
        return hallRepo.save(booking);
    }
}
