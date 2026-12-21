
import java.util.Scanner;

public class CinemaTest {
    private static Scanner input = new Scanner(System.in);

    private static AuthenticationService authenticationService =
            new AuthenticationService();

    private static CinemaService cinemaService = new CinemaService();

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            System.out.println("\n===== CINEMA TICKET MANAGEMENT SYSTEM =====");
            System.out.println("1. Login");
            System.out.println("2. Register");
            System.out.println("3. Exit");

            int choice = readInt("Choose an option: ");

            switch (choice) {
                case 1:
                    login();
                    break;

                case 2:
                    register();
                    break;

                case 3:
                    running = false;
                    System.out.println("Thank you for using the system.");
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }

        input.close();
    }

    private static void register() {
        System.out.println("\n--- CUSTOMER REGISTRATION ---");

        System.out.print("Enter username: ");
        String username = input.nextLine();

        System.out.print("Enter password: ");
        String password = input.nextLine();

        if (authenticationService.registerCustomer(username, password)) {
            System.out.println("Registration successful.");
        } else {
            System.out.println("Registration failed. Username may already exist or input is invalid.");
        }
    }

    private static void login() {
        System.out.println("\n--- LOGIN ---");

        System.out.print("Enter username: ");
        String username = input.nextLine();

        System.out.print("Enter password: ");
        String password = input.nextLine();

        Person user = authenticationService.login(username, password);

        if (user == null) {
            System.out.println("Invalid username or password.");
            return;
        }

        user.displayDetails();

        if (user instanceof Admin) {
            adminMenu();
        } else if (user instanceof Customer) {
            customerMenu((Customer) user);
        }
    }

    private static void adminMenu() {
        boolean loggedIn = true;

        while (loggedIn) {
            System.out.println("\n===== ADMIN MENU =====");
            System.out.println("1. Add Movie");
            System.out.println("2. View Movies");
            System.out.println("3. Remove Movie");
            System.out.println("4. Add Showtime");
            System.out.println("5. View Showtimes");
            System.out.println("6. View All Bookings");
            System.out.println("7. View Reports");
            System.out.println("8. Logout");

            int choice = readInt("Choose an option: ");

            switch (choice) {
                case 1:
                    addMovie();
                    break;

                case 2:
                    displayMovies();
                    break;

                case 3:
                    removeMovie();
                    break;

                case 4:
                    addShowtime();
                    break;

                case 5:
                    displayShowtimes();
                    break;

                case 6:
                    cinemaService.displayAllTickets();
                    break;

                case 7:
                    cinemaService.displayReports();
                    break;

                case 8:
                    loggedIn = false;
                    System.out.println("Admin logged out.");
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private static void customerMenu(Customer customer) {
        boolean loggedIn = true;

        while (loggedIn) {
            System.out.println("\n===== CUSTOMER MENU =====");
            System.out.println("1. View Movies");
            System.out.println("2. View Showtimes");
            System.out.println("3. View Available Seats");
            System.out.println("4. Book Ticket");
            System.out.println("5. View My Bookings");
            System.out.println("6. Pay for Ticket");
            System.out.println("7. Cancel Booking");
            System.out.println("8. Logout");

            int choice = readInt("Choose an option: ");

            switch (choice) {
                case 1:
                    displayMovies();
                    break;

                case 2:
                    displayShowtimes();
                    break;

                case 3:
                    displayAvailableSeats();
                    break;

                case 4:
                    bookTicket(customer);
                    break;

                case 5:
                    cinemaService.displayCustomerTickets(customer);
                    break;

                case 6:
                    payForTicket(customer);
                    break;

                case 7:
                    cancelBooking(customer);
                    break;

                case 8:
                    loggedIn = false;
                    System.out.println("Customer logged out.");
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private static void addMovie() {
        System.out.println("\n--- ADD MOVIE ---");

        System.out.print("Enter movie title: ");
        String title = input.nextLine();

        System.out.print("Enter genre: ");
        String genre = input.nextLine();

        int duration = readInt("Enter duration in minutes: ");
        double rating = readDouble("Enter movie rating: ");

        try {
            cinemaService.addMovie(title, genre, duration, rating);
        } catch (IllegalArgumentException e) {
            System.out.println("Movie not added: " + e.getMessage());
        }
    }

    private static void displayMovies() {
        System.out.println("\n--- MOVIES ---");

        if (cinemaService.getMovies().isEmpty()) {
            System.out.println("No movies available.");
            return;
        }

        for (Movie movie : cinemaService.getMovies()) {
            movie.displayMovie();
            System.out.println("--------------------");
        }
    }

    private static void removeMovie() {
        if (cinemaService.getMovies().isEmpty()) {
            System.out.println("No movies available.");
            return;
        }
        displayMovies();

        int movieId = readInt("Enter movie ID to remove: ");

        if (cinemaService.removeMovie(movieId)) {
            System.out.println("Movie removed successfully.");
        } else {
            System.out.println("Movie not found or it has existing showtimes.");
        }
    }

    private static void addShowtime() {
        if (cinemaService.getMovies().isEmpty()) {
            System.out.println("Add a movie first.");
            return;
        }
        displayMovies();

        int movieId = readInt("Enter movie ID: ");

        System.out.print("Enter date (e.g. 2027-01-08): ");
        String date = input.nextLine();

        System.out.print("Enter start time (e.g. 14:30): ");
        String startTime = input.nextLine();

        Showtime showtime;
        try {
            showtime = cinemaService.addShowtime(movieId, date, startTime);
        } catch (IllegalArgumentException e) {
            System.out.println("Scheduling failed: " + e.getMessage());
            return;
        }

        if (showtime == null) {
            System.out.println("Movie not found. Showtime was not added.");
        } else {
            System.out.println("Showtime added successfully.");
            showtime.displayShowtime();
        }
    }

    private static void displayShowtimes() {
        System.out.println("\n--- SHOWTIMES ---");

        if (cinemaService.getShowtimes().isEmpty()) {
            System.out.println("No showtimes available.");
            return;
        }

        for (Showtime showtime : cinemaService.getShowtimes()) {
            showtime.displayShowtime();
            System.out.println("--------------------");
        }
    }

    private static void displayAvailableSeats() {
        if (cinemaService.getShowtimes().isEmpty()) {
            System.out.println("No showtimes available.");
            return;
        }
        displayShowtimes();

        int showtimeId = readInt("Enter showtime ID: ");

        Showtime showtime = cinemaService.findShowtime(showtimeId);

        if (showtime == null) {
            System.out.println("Showtime not found.");
            return;
        }

        showtime.displaySeats();
    }

    private static void bookTicket(Customer customer) {
        if (cinemaService.getShowtimes().isEmpty()) {
            System.out.println("No showtimes available.");
            return;
        }
        displayShowtimes();

        int showtimeId = readInt("Enter showtime ID: ");

        Showtime showtime = cinemaService.findShowtime(showtimeId);

        if (showtime == null) {
            System.out.println("Showtime not found.");
            return;
        }

        showtime.displaySeats();

        System.out.print("Enter seat number (e.g. A1): ");
        String seatNumber = input.nextLine().trim();

        try {
            Ticket ticket = cinemaService.bookTicket(
                customer,
                showtimeId,
                seatNumber
            );

            System.out.println("Booking successful.");
            ticket.displayTicket();

        } catch (InvalidBookingException e) {
            System.out.println("Booking failed: " + e.getMessage());
        }
    }

    private static void payForTicket(Customer customer) {
        cinemaService.displayCustomerTickets(customer);

        int ticketId = readInt("Enter ticket ID to pay for: ");
        double amount = readDouble("Enter payment amount: ");

        try {
            double change = cinemaService.payTicket(
                customer,
                ticketId,
                amount
            );

            System.out.println("Payment successful.");
            System.out.println("Change: " + change + " birr");

        } catch (InvalidBookingException e) {
            System.out.println("Payment failed: " + e.getMessage());
        }
    }

    private static void cancelBooking(Customer customer) {
        cinemaService.displayCustomerTickets(customer);

        int ticketId = readInt("Enter ticket ID to cancel: ");

        try {
            cinemaService.cancelTicket(customer, ticketId);
            System.out.println("Booking cancelled successfully.");

        } catch (InvalidBookingException e) {
            System.out.println("Cancellation failed: " + e.getMessage());
        }
    }

    private static int readInt(String message) {
        while (true) {
            System.out.print(message);

            try {
                return Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static double readDouble(String message) {
        while (true) {
            System.out.print(message);

            try {
                double value = Double.parseDouble(input.nextLine().trim());
                if (!Double.isFinite(value)) {
                    System.out.println("Please enter a finite number.");
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
