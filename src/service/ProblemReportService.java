package service;

import model.ProblemReport;
import model.User;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;


public class ProblemReportService {
    private static final ArrayList<ProblemReport> problemReports = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void addProblemReport(User user, String description) {
        ProblemReport report = new ProblemReport(user, description, LocalDate.now(), false);
        problemReports.add(report);
    }

    public static void showAllProblemReports() {
        if (problemReports.isEmpty()) {
            System.out.println("No faults have been reported.");
            return;
        }

        int number = 1;
        for (ProblemReport report : problemReports) {
            System.out.println("No." + number + "\n" + report);
            System.out.println("--------------------");
            number++;
        }
    }

    public static void markProblemReport() {

        if (problemReports.isEmpty()) {
            System.out.println("No faults have been reported.");
            return;
        }

        showAllProblemReports();
        System.out.println("Which report do you want to mark as resolved? Enter a number (or 0 to go back):");

        int reportNo;
        try {
            reportNo = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number.");
            return;
        }

        if (reportNo == 0) {
            return;
        }

        if (reportNo < 1 || reportNo > problemReports.size()) {
            System.out.println("No report found with number " + reportNo + ".");
            return;
        }

        ProblemReport report = problemReports.get(reportNo - 1);

        if (!report.isResolved()) {
            System.out.println("Do you want to mark as resolved? Enter yes/no.");
            String answer = scanner.nextLine().trim();

            if (answer.equalsIgnoreCase("yes")) {
                report.setResolved(true);
                System.out.println("Report no." + reportNo + " marked as resolved.");
            } else if (answer.equalsIgnoreCase("no")) {
                System.out.println("No changes made.");
            } else {
                System.out.println("Wrong input, please try again.");
            }
        } else {
            System.out.println("This report is already resolved.");
        }
    }
}
