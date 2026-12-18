
public class Admin extends Person {

    public Admin(String username, String password) {
        super(username, password);
    }

    @Override
    public void displayDetails() {
        System.out.println("Role: " + getRole());
        System.out.println("Username: " + getUsername());
    }

    @Override
    public String getRole() {
        return "Admin";
    }
}
