package com.Project.demo.Controllers;

import com.Project.demo.Services.AvailabilityService;
import com.Project.demo.dto.VenueResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/venues")
public class AvailabilityController {

    @Autowired
    private AvailabilityService availabilityService;

    @GetMapping("/available")
    public ResponseEntity<List<VenueResponse>> getAvailableVenues(
            @RequestParam Long sportId,
            @RequestParam LocalDateTime startTime,
            @RequestParam LocalDateTime endTime) {

        return ResponseEntity.ok(
                availabilityService.findAvailableVenues(
                        sportId, startTime, endTime));
    }
}

