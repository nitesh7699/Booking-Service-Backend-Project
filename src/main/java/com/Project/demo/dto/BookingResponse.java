package com.Project.demo.dto;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookingResponse {
    private Long bookingId;
    private String userName;
    private String status;
    private Long venueId;
    private String venueName;
    private Long slotId;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
}
