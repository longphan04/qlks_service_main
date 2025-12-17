package org.example.booking_hotel_service.services.book;

import org.example.booking_hotel_service.entities.BookedRoom;

import java.util.List;

public interface BookedService {
    List<BookedRoom> getAllBookingsByRoomId(Long roomId);
}
