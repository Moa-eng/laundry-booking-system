package ui;

import enums.TimeSlot;
import enums.UserRole;
import service.BookingService;
import service.UserService;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Menu {

    Scanner scanner = new Scanner(System.in);
    private UserService userService = new UserService();

    public void selectRole(){

        while(true) {
            System.out.println("1. Resident");
            System.out.println("2. Caretaker");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().toLowerCase().trim();

            switch (choice) {
                case "1":
                    //Skapa metod av detta sen

                    System.out.println("Enter apartment number:");
                    String residentId = scanner.nextLine().trim();

                    System.out.println("Enter password:");
                    String residentPin = scanner.nextLine().trim();

                    if (!userService.login(residentId, residentPin)) {
                        System.out.println("Invalid username or password.");
                    } else if (userService.getLoggedInUser().getRole() != UserRole.RESIDENT) {
                        System.out.println("Access denied! Can only be accessed by residents.");
                    } else {
                        System.out.println("Login successful.");
                        showResidentMenu();
                }

                    break;
                case "2":
                    System.out.println("Enter Caretaker ID:");
                    String cartakerId = scanner.nextLine().trim();

                    System.out.println("Enter password:");
                    String cartakerPin = scanner.nextLine().trim();

                    if (!userService.login(cartakerId, cartakerPin)) {
                        System.out.println("Invalid username or password.");
                    } else if (userService.getLoggedInUser().getRole() != UserRole.CARETAKER) {
                        System.out.println("Access denied! Can only be accessed by the caretaker.");
                    } else {
                        System.out.println("Login successful.");
                        showCaretakerMenu();
                    }

                    break;
                case "3":
                    return;
                default:
                    System.out.println("Invalid choice. Please enter 1, 2 or 3!");
            }
        }
    }

    private void showResidentMenu(){
            System.out.println("1. Book laundryroom");
            System.out.println("2. Show bookings");
            System.out.println("3. Report a problem");

            String residentChoice = scanner.nextLine().toLowerCase().trim();

            switch (residentChoice) {
                case "1":
                    while (true) {
                        System.out.print("Enter date (YYYY-MM-DD): ");
                        String residentInput = scanner.nextLine().toLowerCase().trim();
                        try {
                            LocalDate date = LocalDate.parse(residentInput);
                            System.out.println("Showing available slots for: " + date);
                            BookingService.getInstance().showAvailableSlots(date);
                        } catch (DateTimeParseException e) {
                            System.out.println("Wrong input. Try using format YYYY-MM-DD");
                            continue;
                        }
                        System.out.print("Choose a time slot: ");
                        LocalDate date = LocalDate.parse(residentInput);
                        TimeSlot slot = TimeSlot.valueOf(scanner.nextLine().trim().toUpperCase());

                        BookingService.getInstance().createBooking(userService.getLoggedInUser(), date, slot);
                        return;
                    }
                case"2":
                    System.out.println("Here's your booked slots");
                    return;
                case"3":
                    System.out.println("Start with describing your problem: ");
                    String description = scanner.nextLine();
                    System.out.println(description + " \nreporting to caretaker...");
                    //addToProblemReport<> + date + userId
            }
    }

    private void showCaretakerMenu(){
        System.out.println("1. Show problem reports");
        System.out.println("2. Mark laundry room as \"Out of order\"");


        String caretakerChoice = scanner.nextLine().toLowerCase().trim();

        switch (caretakerChoice) {
            case "1":
                //problemReportService.showProblemReport()
            case "2":
                System.out.println("Laundry room is marked \"Out of order\"");
            case "3":
                return;
        }
    }
}
