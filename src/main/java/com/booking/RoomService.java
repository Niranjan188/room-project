package com.booking;

import java.util.concurrent.ConcurrentHashMap;

public class RoomService {
    // Stores Room ID and Booking Status (true = booked)
    private ConcurrentHashMap<Integer, Boolean> roomAvailability = new ConcurrentHashMap<>();

    public String bookRoom(int roomId) {
        // computeIfAbsent ensures atomicity
        Boolean alreadyBooked = roomAvailability.putIfAbsent(roomId, true);
        
        if (alreadyBooked != null && alreadyBooked) {
            return "FAILURE: Room " + roomId + " is already booked.";
        }
        return "SUCCESS: Room " + roomId + " booked successfully.";
    }

    public String cancelBooking(int roomId) {
        if (roomAvailability.containsKey(roomId) && roomAvailability.get(roomId)) {
            roomAvailability.put(roomId, false);
            return "SUCCESS: Booking cancelled.";
        }
        return "FAILURE: No active booking found.";
    }

    public boolean isRoomBooked(int roomId) {
        return roomAvailability.getOrDefault(roomId, false);
    }
}