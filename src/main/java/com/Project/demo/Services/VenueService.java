package com.Project.demo.Services;

import com.Project.demo.dto.VenueRequest;
import com.Project.demo.dto.VenueResponse;

import java.util.List;

public interface VenueService {
    VenueResponse createVenue(VenueRequest request);
    List<VenueResponse> getAllVenues();
    VenueResponse getVenueById(Long id);
    void deleteVenue(Long id);
}
