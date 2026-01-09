package com.Project.demo.Services;

import com.Project.demo.dto.BookingRequest;
import com.Project.demo.dto.BookingResponse;

public interface BookingService {
    void createBooking(BookingRequest request);
    BookingResponse getBooking(Long id);
    void cancelBooking(Long id);
}

