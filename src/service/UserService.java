package service;

import enums.UserRole;
import model.User;

import java.util.HashMap;

public class UserService {
    private HashMap<String, User> users = new HashMap<>();
    private User loggedInUser;

    public UserService() {
        addUser(new User("1001","1234", UserRole.RESIDENT));
        addUser(new User("1002","1234", UserRole.RESIDENT));
        addUser(new User("1003","1234", UserRole.RESIDENT));
        addUser(new User("0000","1234", UserRole.CARETAKER));

    }
    private void addUser(User user) {
        users.put(user.getId(), user);

    }

    public User getLoggedInUser() {
        return loggedInUser;
    }

    public boolean login(String id, String pin) {
            if (users.containsKey(id) && users.get(id).getPin().equals(pin)) {
                loggedInUser = users.get(id);
                System.out.println("Login successful!");
                return true;
            }
        System.out.println("Invalid username or password.");
        return false;
    }

}

