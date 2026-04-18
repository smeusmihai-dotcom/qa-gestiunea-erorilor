import models.User;
import models.AdminUser;
import repository.UserRepository;
import exceptions.InvalidUserDataException;

public class Main {
    public static void main(String[] args) {
        UserRepository repo = new UserRepository();

        try {
            repo.addUser(new User("testuser", 25));
        } catch (InvalidUserDataException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            repo.addUser(new AdminUser("admin", 30, "full_access"));
        } catch (InvalidUserDataException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            repo.addUser(new User("ab", 22));
        } catch (InvalidUserDataException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            repo.addUser(new User("baduser", -5));
        } catch (InvalidUserDataException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("\nValid users added:");
        for (User u : repo.getUsers()) {
            System.out.println(u);
        }
    }
}