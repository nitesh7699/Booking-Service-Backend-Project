package com.Project.demo.Services;

import com.Project.demo.dto.SlotRequest;

public interface SlotService {
    void addSlot(Long venueId, SlotRequest request);
}