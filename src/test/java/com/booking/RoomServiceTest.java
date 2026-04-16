package com.booking;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RoomServiceTest {
    RoomService service = new RoomService();

    @Test
    void testBookingSuccess() {
        String result = service.bookRoom(101);
        assertEquals("SUCCESS: Room 101 booked successfully.", result);
        assertTrue(service.isRoomBooked(101));
    }

    @Test
    void testDoubleBookingFailure() {
        service.bookRoom(102); // First booking
        String result = service.bookRoom(102); // Second booking attempt
        assertTrue(result.contains("FAILURE"));
    }

    @Test
    void testCancellation() {
        service.bookRoom(103);
        service.cancelBooking(103);
        assertFalse(service.isRoomBooked(103));
    }
}