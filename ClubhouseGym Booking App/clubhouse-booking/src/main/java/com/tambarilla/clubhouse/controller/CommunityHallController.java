package com.tambarilla.clubhouse.controller;

import com.tambarilla.clubhouse.dto.HallBookingRequest;
import com.tambarilla.clubhouse.entity.CommunityHallBooking;
import com.tambarilla.clubhouse.service.CommunityHallService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hall")
public class CommunityHallController {

    @Autowired
    private CommunityHallService hallService;

    // POST http://localhost:8080/api/hall/book
    @PostMapping("/book")
    public ResponseEntity<?> bookHall(@RequestBody HallBookingRequest request) {
        try {
            CommunityHallBooking booking = hallService.bookHall(
                    request.getUserId(),
                    request.getBookingDate(),
                    request.getStartTime(),
                    request.getEndTime(),
                    request.getPurpose()
            );
            return ResponseEntity.ok(booking);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // GET http://localhost:8080/api/hall/my-bookings?userId=1
    @GetMapping("/my-bookings")
    public ResponseEntity<?> getMyBookings(@RequestParam Long userId) {
        try {
            List<CommunityHallBooking> bookings = hallService.getUserBookings(userId);
            return ResponseEntity.ok(bookings);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // PUT http://localhost:8080/api/hall/cancel/{id}
    @PutMapping("/cancel/{id}")
    public ResponseEntity<?> cancelBooking(@PathVariable Long id) {
        try {
            CommunityHallBooking booking = hallService.cancelBooking(id);
            return ResponseEntity.ok(booking);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
