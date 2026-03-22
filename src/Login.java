import java.util.HashMap;
import java.util.Map;

public class Login {
    private Map<String, String> users;
    private String currentUser;

    public Login() {
        users = new HashMap<>();
        currentUser = null;
        // Add default users
        users.put("admin", "admin123");
        users.put("user", "user123");
    }

    public boolean login(String username, String password) {
        if (users.containsKey(username) && users.get(username).equals(password)) {
            currentUser = username;
            System.out.println("Login successful. Welcome " + username + "!");
            return true;
        } else {
            System.out.println("Invalid username or password.");
            return false;
        }
    }

    public void logout() {
        if (currentUser != null) {
            System.out.println("Logout successful. Goodbye " + currentUser + "!");
            currentUser = null;
        } else {
            System.out.println("No user is currently logged in.");
        }
    }

    public boolean isAuthenticated() {
        return currentUser != null;
    }
}
