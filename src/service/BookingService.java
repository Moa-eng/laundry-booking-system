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
            if (isOwner(booking, loggedInUser)) {
                userBookings.add(booking);
            }
        }
        return userBookings;
    }

    public boolean createBooking(User user, LocalDate date, TimeSlot slot) {

        if (isSlotBooked(date, slot)) {
            System.out.println("This time is already booked!");
            return false;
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

        Booking match = findBooking(date, slot);
        if (match == null) {
            System.out.println("No matching booking found");
            return false;
        }

        if (!isOwner(match, user) && user.getRole() != UserRole.CARETAKER) {
            System.out.println("You can only cancel your own bookings!");
            return false;
        }

        bookingList.remove(match);

        try {
            fileHandler.updateFile(bookingList);
        } catch (IOException e) {
            System.out.println("Could not update booking file: " + e.getMessage());
        }
        System.out.println("The booking: " + date + " | " + slot + " is canceled");
        return true;
    }

    public boolean isSlotBooked(LocalDate date, TimeSlot slot) {
       return findBooking(date, slot) != null;
    }

    public void showSlots(LocalDate date) {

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

        List<Booking> bookings = getBookingsForUser(loggedInUser);

        if (loggedInUser.getRole() == UserRole.CARETAKER) {
            System.out.println("--- All bookings ---");
            if (bookings.isEmpty()) {
                System.out.println("No bookings found.");
                return;
            }
            for (Booking booking : bookings) {
                System.out.println(booking.getDate() + " | " + booking.getSlot() + " | " + booking.getUserId().getId());
            }
        } else {
            System.out.println("--- My bookings ---");
            if (bookings.isEmpty()) {
                System.out.println("You have no bookings yet!");
                return;
            }
            for (Booking booking : bookings) {
                System.out.println(booking.getDate() + " | " + booking.getSlot());
            }
        }
    }

    private Booking findBooking(LocalDate date, TimeSlot slot) {
        if (date == null || slot == null) {
            return null;
        }
        for (Booking booking : bookingList) {
            if (date.equals(booking.getDate()) && booking.getSlot() == slot) {
                return booking;
            }
        }
        return null;
    }

    private boolean isOwner(Booking booking, User user){
        if (booking == null || user == null) {
            return false;
        }
        User owner = booking.getUserId();
        return owner != null && owner.getId().equals(user.getId());
    }

}
