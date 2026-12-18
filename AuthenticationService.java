
import java.util.ArrayList;

public class AuthenticationService {
    private ArrayList<Person> users;

    public AuthenticationService() {
        users = new ArrayList<>();

        users.add(new Admin("admin", "admin123"));
    }

    public boolean registerCustomer(String username, String password) {
        if (username == null || username.trim().isEmpty()
                || password == null || password.isEmpty()) {
            return false;
        }

        for (Person user : users) {
            if (user.getUsername().equalsIgnoreCase(username.trim())) {
                return false;
            }
        }

        users.add(new Customer(username.trim(), password));
        return true;
    }

    public Person login(String username, String password) {
        if (username == null || password == null) {
            return null;
        }

        for (Person user : users) {
            if (user.getUsername().equalsIgnoreCase(username)
                    && user.getPassword().equals(password)) {
                return user;
            }
        }

        return null;
    }
}
