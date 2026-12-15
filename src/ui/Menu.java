package ui;

import enums.TimeSlot;
import service.BookingService;
import service.UserService;

import java.time.LocalDate;
import java.util.Scanner;

public class Menu {

    Scanner scanner = new Scanner(System.in);
    private UserService userService = new UserService();

    public void selectRole(){
            System.out.println("1. Resident");
            System.out.println("2. Caretaker");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().toLowerCase().trim();

            switch(choice) {
                case "1":
                    showResidentMenu();
                    return;
                case "2":
                    showCaretakerMenu();
                    return;
                case "3":
                    break;
                default:
                    System.out.println("Invalid choice. Please enter 1, 2 or 3!");
        }
    }

    private void showResidentMenu(){
            System.out.println("1. Book laundryroom");
            System.out.println("2. Show bookings");
            System.out.println("3. Report a problem");

            String residentChoice = scanner.nextLine().toLowerCase().trim();

            switch (residentChoice) {
                case "1":
                    // lägg till felhantering när man tex skriver 20261215 istället för 2016-12-15
                    System.out.print("Enter date (YYYY-MM-DD): ");
                    LocalDate date = LocalDate.parse(scanner.nextLine().trim());

                    BookingService.getInstance().showAvailableSlots(date);

                    System.out.print("Choose a time slot: ");
                    TimeSlot slot = TimeSlot.valueOf(scanner.nextLine().trim().toUpperCase());

                    BookingService.getInstance().createBooking(userService.getLoggedInUser(), date, slot);
                    return;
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
