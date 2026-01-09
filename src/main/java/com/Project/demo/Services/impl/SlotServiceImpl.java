package com.Project.demo.Services.impl;

import com.Project.demo.Entities.SlotEntity;
import com.Project.demo.Entities.VenueEntity;
import com.Project.demo.Services.SlotService;
import com.Project.demo.dao.SlotRepository;
import com.Project.demo.dao.VenueRepository;
import com.Project.demo.dto.SlotRequest;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SlotServiceImpl implements SlotService {

    @Autowired
    private SlotRepository slotRepository;

    @Autowired
    private VenueRepository venueRepository;

    @Override
    @Transactional
    public void addSlot(Long venueId, SlotRequest request) {

        VenueEntity venue = venueRepository.findById(venueId)
                .orElseThrow(() -> new RuntimeException("Venue not found"));

        boolean overlapExists =
                slotRepository.existsOverlappingSlot(
                        venueId,
                        request.getStartTime(),
                        request.getEndTime()
                );

        if (overlapExists) {
            throw new IllegalStateException("Slot overlaps with existing slot");
        }

        SlotEntity slot = new SlotEntity();
        slot.setVenue(venue);
        slot.setStartTime(request.getStartTime());
        slot.setEndTime(request.getEndTime());
        slot.setAvailable(true);

        slotRepository.save(slot);
    }
}

