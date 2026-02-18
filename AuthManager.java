
import java.util.*;

public class AuthManager {
    private Map<String, User> users = new HashMap<>();

    public void signup(String username, String password, String role) {
        if (users.containsKey(username)) {
            throw new RuntimeException("User already exists!");
        }
        users.put(username, new User(username, password, role));
        System.out.println("Signup successful!");
    }

    public User login(String username, String password) {
        if (!users.containsKey(username) ||
            !users.get(username).getPassword().equals(password)) {
            throw new RuntimeException("Invalid credentials!");
        }
        System.out.println("Login successful!");
        return users.get(username);
    }
}
