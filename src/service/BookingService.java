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
    public List<Booking> getBookingsForUser(User loggedInUser) {
        if (loggedInUser == null) {
            return List.of();
        }
        if (loggedInUser.getRole() == UserRole.CARETAKER) {
            return List.copyOf(bookingList);
        }
        List<Booking> userBookings = new ArrayList<>();
        for (Booking booking : bookingList) {
            User owner = booking.getUserId();
            if (owner != null && owner.getId() != null && owner.getId().equals(loggedInUser.getId())) {
                userBookings.add(booking);
            }
        }
        return userBookings;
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
        if (user == null || date == null || slot == null) {
            System.out.println("Invalid cancellation request");
            return false;
        }

        Booking match = null;
        for (Booking booking : bookingList) {
            if (date.equals(booking.getDate()) && booking.getSlot() == slot) {
                match = booking;
                break;
            }
        }
        if (match == null) {
            System.out.println("No matching booking found");
            return false;
        }
        User owner = match.getUserId();
        boolean isOwner = owner != null
                && owner.getId() != null
                && owner.getId().equals(user.getId());

        if (!isOwner && user.getRole() != UserRole.CARETAKER) {
            System.out.println("You can only cancel your own bookings!");
            return false;
        }

        bookingList.remove(match);
        // anropa FileHandler här
        System.out.println("The booking: " + date + " | " + slot + " is canceled");
        return true;
    }

    public boolean isSlotBooked(LocalDate date, TimeSlot slot) {
        if (date == null || slot == null) {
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


    public void loadBookings(UserService userService) {
        try {
            List<Booking> loaded = fileHandler.loadBookingFromFile(userService);
            if(loaded !=null ) {
                this.bookingList = new ArrayList<>(loaded);
            }
        } catch (IOException e) {
            System.out.println("Could not load bookings from file: " + e.getMessage());
        }
    }


    public void showBookings(User loggedInUser) {

        if (loggedInUser == null) {
            System.out.println("No user logged in!");
            return;
        }

        if (loggedInUser.getRole() == UserRole.CARETAKER) {
            System.out.println("--- All bookings ---");
            for (Booking booking : bookingList) {
                System.out.println(booking.getDate() + " | " + booking.getSlot() + " | " + booking.getUserId().getId());
            }
            return;
        }
        System.out.println("--- My bookings ---");
        boolean hasBookings = false;
        for (Booking booking : bookingList) {
            User owner = booking.getUserId();
            if (owner != null && owner.getId() != null && owner.getId().equals(loggedInUser.getId())) {
                System.out.println(booking.getDate() + " | " + booking.getSlot());
                hasBookings = true;
            }
        }
        if (!hasBookings) {
            System.out.println("You have no bookings yet!");
        }
    }
}
