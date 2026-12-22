package model;

import enums.TimeSlot;

import java.time.LocalDate;

public class Booking {
    private User userId;
    private LocalDate date;
    private TimeSlot slot;

    public Booking(User userId, LocalDate date, TimeSlot slot) {
        this.userId = userId;
        this.date = date;
        this.slot = slot;
    }

    public User getUserId() {
        return userId;
    }

    public LocalDate getDate() {
        return date;
    }

    public TimeSlot getSlot() {
        return slot;
    }
}
