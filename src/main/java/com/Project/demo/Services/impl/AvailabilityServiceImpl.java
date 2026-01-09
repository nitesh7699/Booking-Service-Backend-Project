package com.Project.demo.Services.impl;

import com.Project.demo.Entities.VenueEntity;
import com.Project.demo.Services.AvailabilityService;
import com.Project.demo.dao.SlotRepository;
import com.Project.demo.dao.VenueRepository;
import com.Project.demo.dto.VenueResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AvailabilityServiceImpl implements AvailabilityService {

    @Autowired
    private VenueRepository venueRepository;

    @Autowired
    private SlotRepository slotRepository;

    @Override
    public List<VenueResponse> findAvailableVenues(
            Long sportId,
            LocalDateTime start,
            LocalDateTime end) {

        List<VenueEntity> venues = venueRepository.findBySportId(sportId);

        return venues.stream()
                .filter(venue ->
                        slotRepository.existsAvailableSlot(
                                venue.getId(), start, end))
                .map(this::mapToResponse)
                .toList();
    }

    private VenueResponse mapToResponse(VenueEntity venue) {
        VenueResponse response = new VenueResponse();
        response.setId(venue.getId());
        response.setName(venue.getName());
        response.setLocation(venue.getLocation());
        response.setSportId(venue.getSportId());
        return response;
    }
}

