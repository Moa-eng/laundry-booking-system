package ui;

import enums.TimeSlot;
import enums.UserRole;
import service.BookingService;
import service.ProblemReportService;
import service.UserService;

import java.util.Scanner;

public class Menu {

    private final Scanner scanner = new Scanner(System.in);
    private final UserService userService = new UserService();
    private final MenuActions menuActions = new MenuActions(scanner, userService);

    public void selectRole() {
        while(true) {
            System.out.println("\n--- Role Menu ---");
            System.out.println("1. Resident");
            System.out.println("2. Caretaker");
            System.out.println("0. Exit");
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

    private void showResidentMenu() {
        while (true) {
            System.out.println("\n--- Resident Menu ---");
            System.out.println("1. Book laundryroom");
            System.out.println("2. Show bookings");
            System.out.println("3. Report a problem");
            System.out.println("0. Back to Role Menu");

            String residentChoice = scanner.nextLine().toLowerCase().trim();

            switch (residentChoice) {
                case "1":
                    menuActions.handleBookLaundryRoom();
                    break;
                case "2":
                    //menuActions.handleShowBookings();
                    break;
                case "3":
                    menuActions.reportProblem(); //menuActions.handleReportProblem();
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Invalid choice. Please enter 1, 2, 3 or 0");
                    break;
            }
        }
    }

    private void showCaretakerMenu() {
        while (true) {
            System.out.println("\n--- Caretaker Menu ---");
            System.out.println("1. Show problem reports");
            System.out.println("2. Mark laundry room as \"Out of order\"");
            System.out.println("0. Back to Caretaker Menu");


            String caretakerChoice = scanner.nextLine().toLowerCase().trim();

            switch (caretakerChoice) {
                case "1":
                    ProblemReportService.showAllProblemReports();
                    break;
                case "2":
                    System.out.println("Laundry room is marked \"Out of order\"");
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Invalig choice. Please enter 1, 2 or 0.");
                    break;
            }
        }
    }
}
