package com.Project.demo.Controllers;

import com.Project.demo.Services.BookingService;
import com.Project.demo.dto.BookingRequest;
import com.Project.demo.dto.BookingResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @PostMapping
    public ResponseEntity<Void> createBooking(
            @RequestBody @Valid BookingRequest request) {

        bookingService.createBooking(request);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookingResponse> getBooking(
            @PathVariable Long id) {

        return ResponseEntity.ok(bookingService.getBooking(id));
    }

    @PutMapping("/{id}/cancel")
    public ResponseEntity<Void> cancelBooking(
            @PathVariable Long id) {

        bookingService.cancelBooking(id);
        return ResponseEntity.ok().build();
    }
}

