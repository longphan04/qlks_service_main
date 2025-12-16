package org.example.booking_hotel_service.dto.response;

import jakarta.persistence.Column;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.example.booking_hotel_service.entities.Room;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@FieldDefaults(level = AccessLevel.PRIVATE)
public class BookingResponse {

    Long bookingId;
    LocalDate checkinDate;
    LocalDate checkoutDate;
    String fullName;
    String email;
    int numOfAdults;
    int numOfChildren;
    int totalNumberOfGuests;
    String bookingConfirmationCode;
    RoomResponse room;

    public BookingResponse(Long bookingId, LocalDate checkinDate, LocalDate checkoutDate, String bookingConfirmationCode) {
        this.bookingId = bookingId;
        this.checkinDate = checkinDate;
        this.checkoutDate = checkoutDate;
        this.bookingConfirmationCode = bookingConfirmationCode;
    }
}
