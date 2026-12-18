package service;

import model.ProblemReport;
import model.User;

import java.time.LocalDate;
import java.util.ArrayList;

public class ProblemReportService {
    private static final ArrayList<ProblemReport> problemReports = new ArrayList<>();

    public static void addProblemReport(User user, String description) {
    ProblemReport report =  new ProblemReport(user, description, LocalDate.now(), false);
    problemReports.add(report);
    }

    public static void showAllProblemReports() {
        if(problemReports.isEmpty()) {
            System.out.println("No faults have been reported.");
            return;
        }
        for (ProblemReport report : problemReports) {
        System.out.println(report);
        System.out.println("--------------------"); //avdelare
        }
    }

}
