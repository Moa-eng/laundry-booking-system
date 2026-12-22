package model;

import java.time.LocalDate;

public class ProblemReport {
    private User userId;
    private String description;
    private LocalDate date;
    private boolean resolved;

    public ProblemReport(User userId, String description, LocalDate date, boolean resolved) {
        this.userId = userId;
        this.description = description;
        this.date = date;
        this.resolved = resolved;
    }

    public boolean isResolved() {
        return resolved;
    }

    public void setResolved(boolean resolved) {
        this.resolved = resolved;
    }

    @Override
    public String toString() {
        return "Reported problem: " + description +
                "\nResident: " + userId.getId() +
                "\nDate: " + date +
                "\nStatus: " + (resolved ? "Resolved" : "Unresolved");
    }
}
