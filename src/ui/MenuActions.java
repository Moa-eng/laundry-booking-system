package ui;

import enums.TimeSlot;
import model.User;
import service.BookingService;
import service.ProblemReportService;
import service.UserService;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class MenuActions {
    private final Scanner scanner;
    private final UserService userService;

    public MenuActions(Scanner scanner, UserService userService) {
        this.scanner = scanner;
        this.userService = userService;
    }

    public void handleBookingLaundryRoom() {
        User currentUser = userService.getLoggedInUser();
        if (currentUser == null) {
            System.out.println("No one is currently logged in");
            return;
        }
        while (true) {
            System.out.println("Enter date (YYYY-MM-DD) or 0 to cancel");
            String input = scanner.nextLine().trim();

            if (input.equals("0")) {
                System.out.println("Booking cancelled");
                return;
            }

            LocalDate date;
            try {
                date = LocalDate.parse(input);
            } catch (DateTimeParseException e) {
                System.out.println("Wrong input. Try using format YYYY-MM-DD or 0 to cancel");
                continue;
            }

            if (date.isBefore(LocalDate.now())) {
                System.out.println("You cannot select a date in the past. Please choose " + LocalDate.now() + " or later");
                continue;
            }

            System.out.println("Showing available slots for: " + date);
            BookingService.getInstance().showSlots(date);
            while (true) {
                TimeSlot selectedSlot = selectTimeSlot();
                if (selectedSlot == null) {
                    break;
                }

                if (BookingService.getInstance().isSlotBooked(date, selectedSlot)) {
                    System.out.println("This slot is already booked! please choose another one.");
                    continue;
                }

                boolean bookingSuccessful = BookingService.getInstance()
                        .createBooking(currentUser, date, selectedSlot);
                if (bookingSuccessful) {
                    System.out.println("Booking successful! You have laundry room booked for: "
                            + selectedSlot + " date " + input);
                    return;
                }
            }
        }
    }

    private TimeSlot selectTimeSlot() {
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

    public void reportProblem() {
        User user = userService.getLoggedInUser();

        System.out.println("Please describe your problem: ");
        String description = scanner.nextLine();
        System.out.println("\nReporting to caretaker...");
        ProblemReportService.addProblemReport(user, description);

        System.out.println("Your report has been sent to the caretaker.");
        System.out.println("Problem: " + description);
        System.out.println("Signed by: " + "Resident: " + user.getId() + ", " + LocalDate.now());
    }

    public void changeLaundryRoomStatus() {
        BookingService bookingService = BookingService.getInstance();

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


