package model;

import enums.UserRole;

public class User {
    private String id;
    private String pin;
    private UserRole role;

    public User(String id, String pin, UserRole role) {
        this.id = id;
        this.pin = pin;
        this.role = role;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPin() {
        return pin;
    }

    public void setPin(String pin) {
        this.pin = pin;
    }

    public UserRole getRole() {
        return role;
    }

    public void setRole(UserRole role) {
        this.role = role;
    }
}
