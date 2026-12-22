package service;

import enums.UserRole;
import model.User;
import java.util.HashMap;
import java.util.Scanner;

public class UserService {
    private HashMap<String, User> users = new HashMap<>();
    private User loggedInUser;
    private final Scanner scanner;

    public UserService(Scanner scanner) {
        this.scanner = scanner;
        addUser(new User("1001", "1234", UserRole.RESIDENT));
        addUser(new User("1002", "1234", UserRole.RESIDENT));
        addUser(new User("1003", "1234", UserRole.RESIDENT));
        addUser(new User("0000", "1234", UserRole.CARETAKER));
    }

    private void addUser(User user) {
        users.put(user.getId(), user);

    }

    public User getLoggedInUser() {
        return loggedInUser;
    }

    public boolean logIn(String id, String pin) {
        loggedInUser = null;
        if (users.containsKey(id) && users.get(id).getPin().equals(pin)) {
            loggedInUser = users.get(id);
            return true;
        }
        return false;
    }

    public boolean handleLogIn(UserRole selectedRole) {
        String id;
        while (true) {
            if (selectedRole == UserRole.RESIDENT) {
                System.out.println("Enter apartment number (or 0 to go back): ");
            } else {
                System.out.println("Enter caretaker ID (or 0 to go back): ");
            }
            id = scanner.nextLine().trim();

            if (id.equals("0")) {
                return false;
            }

            if (!users.containsKey(id)) {
                System.out.println("Invalid user ID, try again!");
            } else {
                break;
            }
        }

        if (!enterPassword(id)) {
            return false;
        }

        if (getLoggedInUser().getRole() != selectedRole) {
            loggedInUser = null;
            System.out.println("Access denied!");
            return false;
        }
        System.out.println("Login successful!");
        return true;
    }

    private boolean enterPassword(String id) {
        while (true) {
            System.out.println("Enter password (or 0 to go back): ");
            String pin = scanner.nextLine().trim();

            if (pin.equals("0")) {
                return false;
            }

            if (!logIn(id, pin)) {
                System.out.println("Invalid password, try again!");
            } else {
                return true;
            }
        }
    }

    public User getUserById(String id) {
        return users.get(id);
    }

}

