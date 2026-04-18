package repository;

import models.User;
import exceptions.InvalidUserDataException;
import java.util.ArrayList;
import java.util.List;

public class UserRepository {
    private List<User> users = new ArrayList<>();

    public void addUser(User user) throws InvalidUserDataException {
        if (user == null) {
            throw new InvalidUserDataException("User object cannot be null.");
        }
        if (user.getUsername() == null || user.getUsername().length() < 3) {
            throw new InvalidUserDataException("Username must have at least 3 characters.");
        }
        if (user.getAge() < 0) {
            throw new InvalidUserDataException("Age cannot be negative.");
        }
        users.add(user);
    }

    public List<User> getUsers() {
        return users;
    }
}