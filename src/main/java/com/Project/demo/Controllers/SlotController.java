package com.Project.demo.Controllers;

import com.Project.demo.Services.SlotService;
import com.Project.demo.dto.SlotRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/venues/{venueId}/slots")
public class SlotController {

    @Autowired
    private SlotService slotService;

    @PostMapping
    public ResponseEntity<Void> addSlot(
            @PathVariable Long venueId,
            @RequestBody @Valid SlotRequest request) {

        slotService.addSlot(venueId, request);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
