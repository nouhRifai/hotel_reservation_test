package hotel.service;

import hotel.domain.User;
import hotel.exception.InvalidInputException;
import hotel.exception.NotFoundException;

import java.util.ArrayList;

public class UserService {

    private final ArrayList<User> users;


    public UserService(ArrayList<User> users) {
        this.users = users;
    }

    public void setUser(int userId, int balance) {
        if (userId <= 0) throw new InvalidInputException("User Id must be > 0");
        if (balance < 0) throw new InvalidInputException("Balance must be >= 0");

        User existing = findUser(userId);
        if (existing == null) {
            users.add(new User(userId, balance));
        } else {
            existing.setBalance(balance);
        }
    }

    User findUser(int userId) {
        for (User u : users) {
            if (u.getUserId() == userId) return u;
        }
        return null;
    }

    public User requireUser(int userId) {
        for (User u : users) {
            if (u.getUserId() == userId) return u;
        }
        throw new NotFoundException("User Id not found: " + userId);
    }
}
