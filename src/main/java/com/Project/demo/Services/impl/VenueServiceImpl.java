package com.Project.demo.Services.impl;

import com.Project.demo.Entities.VenueEntity;
import com.Project.demo.Services.VenueService;
import com.Project.demo.dao.VenueRepository;
import com.Project.demo.dto.VenueRequest;
import com.Project.demo.dto.VenueResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VenueServiceImpl implements VenueService {

    @Autowired
    private VenueRepository venueRepository;

    @Autowired
    private SportsClient sportsClient;

    @Override
    public VenueResponse createVenue(VenueRequest request) {

        if (!sportsClient.isValidSport(request.getSportId())) {
            throw new IllegalArgumentException("Invalid sport");
        }

        VenueEntity venue = new VenueEntity();
        venue.setName(request.getName());
        venue.setLocation(request.getLocation());
        venue.setSportId(request.getSportId());

        venueRepository.save(venue);
        return mapToResponse(venue);
    }

    @Override
    public List<VenueResponse> getAllVenues() {
        return venueRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public VenueResponse getVenueById(Long id) {
        VenueEntity venue = venueRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Venue not found"));
        return mapToResponse(venue);
    }

    @Override
    public void deleteVenue(Long id) {
        venueRepository.deleteById(id);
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

