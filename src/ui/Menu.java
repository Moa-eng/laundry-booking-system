package ui;

import enums.UserRole;
import service.BookingService;
import service.ProblemReportService;
import service.UserService;
import java.util.Scanner;

public class Menu {

    private final Scanner scanner = new Scanner(System.in);
    private final UserService userService = new UserService(scanner);
    private final MenuActions menuActions = new MenuActions(scanner, userService);

    public void welcomeMenu(){
        System.out.println("=========================================");
        System.out.println("      WELCOME TO THE LAUNDRY ROOM");
        System.out.println("=========================================");
        System.out.println("Opening hours: 06:00 - 22:00 (Every day)");
        System.out.println("-----------------------------------------");
    }

    public void selectRole() {
        BookingService.getInstance().loadBookings(userService);
        while (true) {
            System.out.println("\n--- Role Menu ---");
            System.out.println("1. Resident");
            System.out.println("2. Caretaker");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().toLowerCase().trim();

            switch (choice) {
                case "1":
                    if (userService.handleLogIn(UserRole.RESIDENT)) {
                        showResidentMenu();
                    }
                    break;
                case "2":
                    if (userService.handleLogIn(UserRole.CARETAKER)) {
                        showCaretakerMenu();
                    }
                    break;
                case "0":
                    return;

                default:
                    System.out.println("Invalid choice. Please enter 1, 2 or 0!");
                    break;
            }
        }
    }

    private void showResidentMenu() {
        while (true) {
            System.out.println("\n--- Resident Menu ---");
            System.out.println("1. Book laundryroom");
            System.out.println("2. Show bookings");
            System.out.println("3. Cancel booking");
            System.out.println("4. Report a problem");
            System.out.println("0. Back to Role Menu");

            String residentChoice = scanner.nextLine().toLowerCase().trim();

            switch (residentChoice) {
                case "1":
                    menuActions.handleBookingLaundryRoom();
                    break;
                case "2":
                    BookingService.getInstance().showBookings(userService.getLoggedInUser());
                    break;
                case "3":
                    menuActions.handleCancelBooking();
                    break;
                case "4":
                    menuActions.reportProblem(scanner);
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
            System.out.println("2. Handle laundry room status");
            System.out.println("3. Handle problem reports");
            System.out.println("4. Show residents bookings");
            System.out.println("0. Back to Role Menu");


            String caretakerChoice = scanner.nextLine().toLowerCase().trim();

            switch (caretakerChoice) {
                case "1":
                    ProblemReportService.showAllProblemReports();
                    break;
                case "2":
                    menuActions.changeLaundryRoomStatus(scanner);
                    break;
                case "3":
                    ProblemReportService.markProblemReport(scanner);
                    break;
                case "4":
                    BookingService.getInstance().showBookings(userService.getLoggedInUser());
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Invalid choice. Please enter 1, 2, 3, 4 or 0.");
                    break;
            }
        }
    }
}
