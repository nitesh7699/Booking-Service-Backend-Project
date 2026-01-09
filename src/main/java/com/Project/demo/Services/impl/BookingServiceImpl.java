package com.Project.demo.Services.impl;

import com.Project.demo.Entities.BookingEntity;
import com.Project.demo.Entities.SlotEntity;
import com.Project.demo.Enums.BookingStatus;
import com.Project.demo.Services.BookingService;
import com.Project.demo.dao.BookingRepository;
import com.Project.demo.dao.SlotRepository;
import com.Project.demo.dto.BookingRequest;
import com.Project.demo.dto.BookingResponse;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class BookingServiceImpl implements BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private SlotRepository slotRepository;

    @Override
    @Transactional
    public void createBooking(BookingRequest request) {

        SlotEntity slot = slotRepository.findByIdForUpdate(request.getSlotId())
                .orElseThrow(() -> new RuntimeException("Slot not found"));

        if (!slot.isAvailable()) {
            throw new IllegalStateException("Slot already booked");
        }

        slot.setAvailable(false);

        BookingEntity booking = new BookingEntity();
        booking.setSlot(slot);
        booking.setUserName(request.getUserName());
        booking.setStatus(BookingStatus.CONFIRMED);

        bookingRepository.save(booking);
    }

    @Override
    public BookingResponse getBooking(Long id) {
        BookingEntity booking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        BookingResponse response = new BookingResponse();
        response.setBookingId(booking.getId());
        response.setUserName(booking.getUserName());
        response.setStatus(booking.getStatus().name());
        response.setSlotId(booking.getSlot().getId());
        return response;
    }

    @Override
    @Transactional
    public void cancelBooking(Long id) {

        BookingEntity booking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        if (booking.getStatus() == BookingStatus.CANCELLED) {
            return;
        }

        booking.setStatus(BookingStatus.CANCELLED);
        booking.getSlot().setAvailable(true);
    }
}
