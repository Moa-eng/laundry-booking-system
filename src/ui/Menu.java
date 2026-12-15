package ui;

import service.BookingService;

import java.util.Scanner;

public class Menu {

    Scanner scanner = new Scanner(System.in);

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
                    //BookingService.getInstance().showAvaliableSlots();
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
