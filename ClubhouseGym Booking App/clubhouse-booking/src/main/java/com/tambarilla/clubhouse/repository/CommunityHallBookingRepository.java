package com.tambarilla.clubhouse.repository;

import com.tambarilla.clubhouse.entity.CommunityHallBooking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface CommunityHallBookingRepository extends JpaRepository<CommunityHallBooking, Long> {
    List<CommunityHallBooking> findByUserId(Long userId);

    // Overlap Query: Checks if any existing confirmed booking clashes on the same date
    @Query("SELECT b FROM CommunityHallBooking b WHERE b.bookingDate = :date " +
           "AND b.status = 'CONFIRMED' " +
           "AND b.startTime < :endTime AND b.endTime > :startTime")
    List<CommunityHallBooking> findOverlappingBookings(
        @Param("date") LocalDate date, 
        @Param("startTime") LocalTime startTime, 
        @Param("endTime") LocalTime endTime
    );
    // Spring Data JPA takes your Java parameters and maps them to the query placeholders marked with :
    
}
// Suppose the user requests:
// Date:
// 2026-09-10

// Start:
// 11:00

// End:
// 13:00

// Service calls:

// findOverlappingBookings(
//     2026-09-10,
//     11:00,
//     13:00
// );

// //e query parameters become:

// :date      = 2026-09-10
// :startTime = 11:00
// :endTime   = 13:00

// Now suppose database contains:

// Booking A
// Date: 2026-09-10
// 10:00 → 12:00
// CONFIRMED

// Query checks:

// Same date?
// YES

// CONFIRMED?
// YES

// 10:00 < 13:00?
// YES

// 12:00 > 11:00?
// YES