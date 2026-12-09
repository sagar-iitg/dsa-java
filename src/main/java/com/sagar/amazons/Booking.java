package com.sagar.amazons;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

record Booking(String id, String roomId, LocalDateTime start, LocalDateTime end) {}

class MeetingRoomBookingService {
    private final Map<String, List<Booking>> bookingsByRoom = new HashMap<>();

    MeetingRoomBookingService(Set<String> roomIds) {
        for (String roomId : roomIds) {
            bookingsByRoom.put(roomId, new ArrayList<>());
        }
    }

    public synchronized Booking book(
            String roomId, LocalDateTime start, LocalDateTime end) {

        List<Booking> roomBookings = bookingsByRoom.get(roomId);
        if (roomBookings == null) {
            throw new IllegalArgumentException("Unknown room: " + roomId);
        }
        if (!start.isBefore(end)) {
            throw new IllegalArgumentException("Start must be before end");
        }

        for (Booking existing : roomBookings) {
            if (start.isBefore(existing.end()) && existing.start().isBefore(end)) {
                throw new IllegalStateException("Room is already booked for that time");
            }
        }

        Booking booking = new Booking(UUID.randomUUID().toString(), roomId, start, end);
        roomBookings.add(booking);
        return booking;
    }

    public synchronized void cancel(String bookingId) {
        for (List<Booking> roomBookings : bookingsByRoom.values()) {
            if (roomBookings.removeIf(booking -> booking.id().equals(bookingId))) {
                return;
            }
        }

        throw new IllegalArgumentException("Unknown booking: " + bookingId);
    }

    public static void main(String[] args) {
        MeetingRoomBookingService service =
                new MeetingRoomBookingService(Set.of("Room A", "Room B"));

        LocalDateTime ten = LocalDateTime.of(2026, 12, 10, 10, 0);
        LocalDateTime eleven = ten.plusHours(1);
        LocalDateTime twelve = ten.plusHours(2);

        Booking firstBooking = service.book("Room A", ten, eleven);
        System.out.println("Booked Room A from 10:00 to 11:00");

        try {
            service.book("Room A", ten.plusMinutes(30), eleven.plusMinutes(30));
        } catch (IllegalStateException e) {
            System.out.println("Rejected overlapping booking: " + e.getMessage());
        }

        service.book("Room A", eleven, twelve);
        System.out.println("Booked Room A from 11:00 to 12:00");

        service.cancel(firstBooking.id());
        System.out.println("Cancelled the 10:00 booking");

        service.book("Room A", ten, eleven);
        System.out.println("Booked the 10:00 slot again");
    }
}