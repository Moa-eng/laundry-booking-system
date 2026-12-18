package service;

import enums.UserRole;
import model.User;

import java.util.HashMap;
import java.util.Scanner;

public class UserService {
    private HashMap<String, User> users = new HashMap<>();
    private User loggedInUser;
    private final Scanner scanner = new Scanner(System.in);
    UserRole userRole;

    public UserService() {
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
        if(users.containsKey(id) && users.get(id).getPin().equals(pin)) {
            loggedInUser = users.get(id);
            return true;
        }
        return false;
    }

    public boolean handleLogIn(UserRole selectedRole) {
        if(selectedRole == UserRole.RESIDENT) {
            System.out.println("Enter apartment number: ");
        } else {
            System.out.println("Enter caretaker ID: ");
        }
        String id = scanner.nextLine().trim();

        System.out.println("Enter password: ");
        String pin = scanner.nextLine().trim();

        if(!logIn(id, pin)) {
            System.out.println("Invalid username or password.");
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
    public User getUserById(String id) {
        return users.get(id);
    }

}

