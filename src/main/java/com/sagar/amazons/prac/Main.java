package com.sagar.amazons.prac;

import java.util.*;

final class Booking {
    private final int start;
    private final int end;

    Booking(int start, int end) {
        this.start = start;
        this.end = end;
    }

    int getStart() {
        return start;
    }

    int getEnd() {
        return end;
    }
}

class MeetingRoomBookingService {
    private final Map<Integer, List<Booking>> bookingsByRoom = new HashMap<>();

    MeetingRoomBookingService(Set<Integer> roomIds) {
        for (int roomId : roomIds) {
            bookingsByRoom.put(roomId, new ArrayList<>());
        }
    }

    public synchronized void book(int roomId, int start, int end) {
        if (start < 0 || start >= end || end > 24) {
            throw new IllegalArgumentException("Expected 0 <= start < end <= 24");
        }

        List<Booking> roomBookings = getRoomBookings(roomId);

        for (Booking existing : roomBookings) {
            // Strict comparisons allow back-to-back bookings.
            if (start < existing.getEnd() && existing.getStart() < end) {
                throw new IllegalStateException("Room is already booked for that time");
            }
        }

        roomBookings.add(new Booking(start, end));
    }

    public synchronized void cancel(int roomId, int start) {
        List<Booking> roomBookings = getRoomBookings(roomId);

        // Within one room, only one booking can start at this hour.
        boolean removed = roomBookings.removeIf(booking -> booking.getStart() == start);
        if (!removed) {
            throw new IllegalArgumentException(
                    "No booking in room " + roomId + " starts at " + start);
        }
    }

    private List<Booking> getRoomBookings(int roomId) {
        List<Booking> roomBookings = bookingsByRoom.get(roomId);
        if (roomBookings == null) {
            throw new IllegalArgumentException("Unknown room: " + roomId);
        }
        return roomBookings;
    }
}

public class Main {
    public static void main(String[] args) {
        MeetingRoomBookingService service =
                new MeetingRoomBookingService(Set.of(101, 102));

        service.book(101, 10, 11);
        service.book(101, 11, 12); // Same room, back-to-back.
        service.book(102, 10, 11); // Same time, different room.

        service.cancel(101, 10);   // Remove the 10–11 booking in room 101.
        service.book(101, 10, 11); // The slot is free again.

        System.out.println("Rebooked room 101 from 10 to 11");
    }
}