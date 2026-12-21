
import java.util.ArrayList;
import java.time.format.DateTimeParseException;

public class CinemaService {
    private ArrayList<Movie> movies;
    private ArrayList<Showtime> showtimes;
    private ArrayList<Ticket> tickets;

    private int nextMovieId = 1;
    private int nextShowtimeId = 1;
    private int nextTicketId = 1;

    public CinemaService() {
        movies = new ArrayList<>();
        showtimes = new ArrayList<>();
        tickets = new ArrayList<>();
    }

    public void addMovie(String title, String genre, int duration, double rating) {
        if (title == null || title.trim().isEmpty()
                || genre == null || genre.trim().isEmpty()) {
            throw new IllegalArgumentException("Title and genre are required.");
        }
        if (duration <= 0) {
            throw new IllegalArgumentException("Duration must be greater than zero.");
        }
        if (!Double.isFinite(rating) || rating < 0 || rating > 10) {
            throw new IllegalArgumentException("Rating must be between 0 and 10.");
        }
        Movie movie = new Movie(nextMovieId++, title.trim(), genre.trim(), duration, rating);
        movies.add(movie);
        System.out.println("Movie added successfully.");
    }

    public ArrayList<Movie> getMovies() {
        return movies;
    }

    public Movie findMovie(int movieId) {
        for (Movie movie : movies) {
            if (movie.getMovieId() == movieId) {
                return movie;
            }
        }
        return null;
    }

    public boolean removeMovie(int movieId) {
        Movie movie = findMovie(movieId);

        if (movie == null) {
            return false;
        }

        for (Showtime showtime : showtimes) {
            if (showtime.getMovie() == movie) {
                return false;
            }
        }

        movies.remove(movie);
        return true;
    }

    public Showtime addShowtime(int movieId, String date, String startTime) {
        Movie movie = findMovie(movieId);

        if (movie == null) {
            return null;
        }

        if (date == null || startTime == null) {
            throw new IllegalArgumentException("Enter a valid date and time.");
        }
        Showtime showtime = new Showtime(nextShowtimeId, movie, date.trim(), startTime.trim());
        try {
            for (Showtime existing : showtimes) {
                if (showtime.getStartDateTime().isBefore(existing.getEndDateTime())
                        && existing.getStartDateTime().isBefore(showtime.getEndDateTime())) {
                    throw new IllegalArgumentException("The cinema hall is occupied during this time.");
                }
            }
            showtime.getStartDateTime();
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Use date YYYY-MM-DD and time HH:mm.");
        }
        nextShowtimeId++;

        showtimes.add(showtime);
        return showtime;
    }

    public ArrayList<Showtime> getShowtimes() {
        return showtimes;
    }

    public Showtime findShowtime(int showtimeId) {
        for (Showtime showtime : showtimes) {
            if (showtime.getShowtimeId() == showtimeId) {
                return showtime;
            }
        }
        return null;
    }

    public Ticket bookTicket(Customer customer, int showtimeId, String seatNumber)
            throws InvalidBookingException {

        Showtime showtime = findShowtime(showtimeId);

        if (showtime == null) {
            throw new InvalidBookingException("Showtime not found.");
        }

        Seat seat = showtime.findSeat(seatNumber);

        if (seat == null) {
            throw new InvalidBookingException("Seat does not exist.");
        }

        if (seat.isBooked()) {
            throw new InvalidBookingException("This seat is already booked.");
        }

        seat.setBooked(true);

        Ticket ticket = new Ticket(
            nextTicketId++, customer, showtime, seat
        );

        tickets.add(ticket);
        return ticket;
    }

    public double payTicket(Customer customer, int ticketId, double amount)
            throws InvalidBookingException {

        Ticket ticket = findCustomerTicket(customer, ticketId);

        if (ticket == null) {
            throw new InvalidBookingException("Ticket not found.");
        }

        if (ticket.isCancelled()) {
            throw new InvalidBookingException("This ticket has been cancelled.");
        }

        if (ticket.isPaid()) {
            throw new InvalidBookingException("This ticket has already been paid.");
        }

        if (Double.isNaN(amount) || Double.isInfinite(amount) || amount <= 0) {
            throw new InvalidBookingException("Invalid payment amount.");
        }

        if (amount < ticket.getPrice()) {
            throw new InvalidBookingException("Insufficient payment.");
        }

        ticket.setPaid(true);
        return amount - ticket.getPrice();
    }

    public void cancelTicket(Customer customer, int ticketId)
            throws InvalidBookingException {

        Ticket ticket = findCustomerTicket(customer, ticketId);

        if (ticket == null) {
            throw new InvalidBookingException("Ticket not found.");
        }

        if (ticket.isCancelled()) {
            throw new InvalidBookingException("This ticket is already cancelled.");
        }

        if (ticket.isPaid()) {
            throw new InvalidBookingException("Paid tickets cannot be cancelled.");
        }

        ticket.setCancelled(true);
        ticket.getSeat().setBooked(false);
    }

    private Ticket findCustomerTicket(Customer customer, int ticketId) {
        for (Ticket ticket : tickets) {
            if (ticket.getTicketId() == ticketId
                    && ticket.getCustomer() == customer) {
                return ticket;
            }
        }
        return null;
    }

    public void displayCustomerTickets(Customer customer) {
        boolean found = false;

        for (Ticket ticket : tickets) {
            if (ticket.getCustomer() == customer) {
                ticket.displayTicket();
                found = true;
            }
        }

        if (!found) {
            System.out.println("You have no bookings.");
        }
    }

    public void displayAllTickets() {
        if (tickets.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }

        for (Ticket ticket : tickets) {
            ticket.displayTicket();
        }
    }

    public void displayReports() {
        int totalTickets = tickets.size();
        int paidTickets = 0;
        int cancelledTickets = 0;
        double totalRevenue = 0;

        for (Ticket ticket : tickets) {
            if (ticket.isCancelled()) {
                cancelledTickets++;
            } else if (ticket.isPaid()) {
                paidTickets++;
                totalRevenue += ticket.getPrice();
            }
        }

        System.out.println("\n--- CINEMA REPORT ---");
        System.out.println("Total tickets created: " + totalTickets);
        System.out.println("Paid tickets: " + paidTickets);
        System.out.println("Cancelled tickets: " + cancelledTickets);
        System.out.println("Total revenue: " + totalRevenue + " birr");
    }
}
