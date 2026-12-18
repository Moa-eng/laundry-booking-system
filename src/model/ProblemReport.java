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

    public User getUserId() {
        return userId;
    }

    public void setUserId(User userId) {
        this.userId = userId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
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
