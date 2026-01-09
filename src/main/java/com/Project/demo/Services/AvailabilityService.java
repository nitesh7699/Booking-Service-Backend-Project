package com.Project.demo.Services;

import com.Project.demo.dto.VenueResponse;

import java.time.LocalDateTime;
import java.util.List;

public interface AvailabilityService {
    List<VenueResponse> findAvailableVenues(
            Long sportId,
            LocalDateTime start,
            LocalDateTime end);
}
