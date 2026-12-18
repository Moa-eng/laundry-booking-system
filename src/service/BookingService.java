package service;

import enums.TimeSlot;
import enums.UserRole;
import model.Booking;
import model.User;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BookingService {

    private static BookingService instance;
    private List<Booking> bookingList;
    private boolean isOutOfOrder;
    private FileHandler fileHandler = new FileHandler();

    private BookingService() {
        this.bookingList = new ArrayList<>();
        this.isOutOfOrder = false;
    }

    public static BookingService getInstance() {
        if (instance == null) {
            instance = new BookingService();
        }
        return instance;
    }

    public boolean createBooking(User user, LocalDate date, TimeSlot slot) {
        if (isOutOfOrder) {
            System.out.println("The laundryroom is out of order!");
            return false;
        }

        for (Booking booking : bookingList) {
            if (booking.getDate().equals(date) && booking.getSlot() == slot) {
                System.out.println("This time is already booked!");
                return false;
            }
        }

        Booking newBooking = new Booking(user, date, slot);
        bookingList.add(newBooking);

        try {
            fileHandler.saveBookingToFile(newBooking);
        } catch (IOException e) {
            System.out.println("Could not save the booking to file: " + e.getMessage());
        }

        return true;

    }

    public boolean cancelBooking(User user, LocalDate date, TimeSlot slot) {
        Booking toRemove = null;

        for (Booking booking : bookingList) {
            if (booking.getDate().equals(date) && booking.getSlot() == slot) {

                if (booking.getUserId().getId().equals(user.getId()) || user.getRole() == UserRole.CARETAKER) {
                    toRemove = booking;
                    break;
                } else {
                    System.out.println("You can only cancel your own booking!");
                    return false;
                }
            }
        }
        if (toRemove != null) {
            bookingList.remove(toRemove);
            // anropa FileHandler
            System.out.println("The booking is canceled!");
            return true;
        }

        System.out.println("No matching booking found!");
        return false;
    }

    public boolean isSlotBooked(LocalDate date, TimeSlot slot) {
        if(date == null || slot == null) {
            return false;
        }
        for (Booking booking : bookingList) {
            if (date.equals(booking.getDate()) && booking.getSlot() == slot) {
                return true;
            }
        }
        return false;
    }

    public void showSlots(LocalDate date) {
        if (isOutOfOrder) {
            System.out.println("NOTE: The laundry room is marked as out of service!");
        }

        System.out.println("\nChoose a time slot");
        TimeSlot[] slots = TimeSlot.values();

        for (int i = 0; i < slots.length; i++) {
            TimeSlot slot = slots[i];
            String status = isSlotBooked(date, slot) ? "[BOOKED]" : "[VACANT]";
            System.out.println((i + 1) + ". " + slot + " " + status);
        }
    }

public void setOutOfOrder(boolean outOfOrder) {
    this.isOutOfOrder = outOfOrder;
    System.out.println("The laundryrooms status is changed to: " + (outOfOrder ? "[OUT OF ORDER]" : "[IN USE]"));
}

public boolean isOutOfOrder() {
    return isOutOfOrder;
}


public void loadBookings() {
    try {
        this.bookingList = fileHandler.loadBookingFromFile(new UserService());
    } catch (IOException e) {
        System.out.println("Could not load bookings from file: " + e.getMessage());
    }
}


public void showBookings(User loggedInUser) {

        if (loggedInUser == null) {
            System.out.println("No user logged in!");
        }

        if (loggedInUser.getRole() == UserRole.CARETAKER) {
            System.out.println("--- All bookings ---");
            for (Booking booking : bookingList) {
                System.out.println(booking.getDate() + " | " + booking.getSlot() + " | " + booking.getUserId());
            }
        } else {
            System.out.println("--- My bookings ---");
            boolean hasBookings = false;
            for (Booking booking : bookingList) {
                if (booking.getUserId().getId().equals(loggedInUser.getId())) {
                    System.out.println(booking.getDate() + " | " + booking.getSlot());
                    hasBookings = true;
                }
            }
            if (!hasBookings) {
                System.out.println("You have no bookings yet!");
            }
        }
}



}
