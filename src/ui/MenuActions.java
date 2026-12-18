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

    public void handleBookLaundryRoom() {
////        !!När funktionen för loggedInUser finns!!
//        User currentUser = userService.getLoggedInUser();
//        if(currentUser == null) {
//            System.out.println("No one is currently logged in");
//            return;
//        }
        while (true) {
            System.out.print("Enter date (YYYY-MM-DD) or 0 to cancel ");
            String input = scanner.nextLine().trim();

            if(input.equals("0")) {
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
            BookingService.getInstance().showAvailableSlots(date);
//// När logiken för våra enums är färdiga
//            System.out.print("Choose a time slot (e.g. 06-10): ");
//            String slotInput = scanner.nextLine().trim();
//
//            TimeSlot slot = TimeSlot.fromUserInput(slotInput);
//            if (slot == null) {
//                System.out.println("Invalid time slot. Please enter e.g. 06-10.");
//                continue;
//            }
//
//            bookingService.createBooking(currentUser, date, slot);
            System.out.print("Choose a time slot: ");
            String slotInput = scanner.nextLine().trim();

            try {
                TimeSlot slot = TimeSlot.valueOf(slotInput);
                BookingService.getInstance().createBooking(userService.getLoggedInUser(), date, slot);
                return;
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid time slot. Please try again.");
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
    }

