package ui;

import enums.TimeSlot;
import model.Booking;
import model.ProblemReport;
import model.User;
import service.BookingService;
import service.ProblemReportService;
import service.UserService;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class MenuActions {
    private final Scanner scanner;
    private final UserService userService;
    BookingService bookingService = BookingService.getInstance();

    public MenuActions(Scanner scanner, UserService userService) {
        this.scanner = scanner;
        this.userService = userService;
    }

    public void handleBookingLaundryRoom() {
        User currentUser = userService.getLoggedInUser();
        if (bookingService.isOutOfOrder()) {
            System.out.println("NOTE: The laundry room is out of order!");
            return;
        }
        while (true) {
            LocalDate date = selectDate(scanner);
            if (date == null) {
                return;
            }

            if (date.isBefore(LocalDate.now())) {
                System.out.println("You cannot select a date in the past. Please choose " + LocalDate.now() + " or later");
                continue;
            }

            System.out.println("Showing available slots for: " + date);
            bookingService.showSlots(date);
            if (bookSlot(currentUser, date)) {
                return;
            }
        }
    }

    private LocalDate selectDate(Scanner scanner) {
        while (true) {
            System.out.println("Enter date (YYYY-MM-DD) or 0 to cancel");
            String input = scanner.nextLine().trim();

            if (input.equals("0")) {
                System.out.println("Booking cancelled");
                return null;
            }

            LocalDate date;
            try {
                date = LocalDate.parse(input);
            } catch (DateTimeParseException e) {
                System.out.println("Wrong input. Try using format YYYY-MM-DD or 0 to cancel");
                continue;
            }
            return date;
        }
    }

    private boolean bookSlot(User currentUser, LocalDate date) {
        while (true) {
            TimeSlot selectedSlot = selectTimeSlot(scanner);
            if (selectedSlot == null) {
                return false;
            }

            if (bookingService.isSlotBooked(date, selectedSlot)) {
                System.out.println("This slot is already booked! Please choose another one.");
                continue;
            }

            boolean bookingSuccessful = bookingService
                    .createBooking(currentUser, date, selectedSlot);
            if (bookingSuccessful) {
                System.out.println("Booking successful! You have laundry room booked for: "
                        + selectedSlot + " date " + date);
                return true;
            }
        }
    }


    public void handleCancelBooking() {
        User currentUser = userService.getLoggedInUser();

        while (true) {
            List<Booking> bookings = bookingService.getBookingsForUser(currentUser);
            if (bookings.isEmpty()) {
                System.out.println("You have no bookings to cancel.");
                return;
            }

            Booking selected = selectBooking(bookings, scanner);
            if (selected == null) {
                return;
            }

            boolean cancelled = bookingService.cancelBooking(
                    currentUser,
                    selected.getDate(),
                    selected.getSlot()
            );
            if (cancelled) {
                return;
            }
        }
    }

    private Booking selectBooking(List<Booking> bookings, Scanner scanner) {
        while (true) {
            System.out.println("\n--- Select a booking to cancel ---");
            for (int i = 0; i < bookings.size(); i++) {
                Booking b = bookings.get(i);
                System.out.println((i + 1) + ". " + b.getDate() + " | " + b.getSlot());
            }
            System.out.println("Enter the number of the booking to cancel (or 0 to abort):");

            String input = scanner.nextLine().trim();
            if (input.equals("0")) {
                System.out.println("Cancellation aborted");
                return null;
            }

            int choice;
            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Wrong input. Please enter a number from the list or 0 to abort.");
                continue;
            }

            if (choice < 1 || choice > bookings.size()) {
                System.out.println("Invalid choice. Pick between 1 and " + bookings.size() + ".");
                continue;
            }

            return bookings.get(choice - 1);
        }
    }

    private TimeSlot selectTimeSlot(Scanner scanner) {
        TimeSlot[] slots = TimeSlot.values();

        while (true) {
            System.out.println("Enter your choice (or 0 to go back) ");
            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());
                if (choice == 0) {
                    return null;
                }
                if (choice >= 1 && choice <= slots.length) {
                    return slots[choice - 1];
                }
                System.out.println("Invalid time slot!");

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }
        }
    }

    public void reportProblem(Scanner scanner) {
        User user = userService.getLoggedInUser();

        System.out.println("Please describe your problem: ");
        String description = scanner.nextLine();
        System.out.println("\nReporting to caretaker...");
        ProblemReportService.addProblemReport(user, description);

        System.out.println("Your report has been sent to the caretaker.");
        System.out.println("Problem: " + description);
        System.out.println("Signed by: " + "Resident: " + user.getId() + ", " + LocalDate.now());
    }

    public void changeLaundryRoomStatus(Scanner scanner) {

        if (!bookingService.isOutOfOrder()) {
            System.out.println("Do you want to mark the laundry room as out of order? Enter yes/no");
        } else {
            System.out.println("The laundry room is out of order. Make it available? Enter yes/no");
        }

        String answer = scanner.nextLine().trim();

        if (answer.equalsIgnoreCase("Yes")) {
            bookingService.setOutOfOrder(!bookingService.isOutOfOrder());
        } else if (answer.equalsIgnoreCase("No")) {
            System.out.println("No changes made. The laundry room is still "
                    + (bookingService.isOutOfOrder() ? "[OUT OF ORDER]" : "[IN USE]"));
        } else {
            System.out.println("Invalid answer. Please enter yes or no.");
        }
    }
}


