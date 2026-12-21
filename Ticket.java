
public class Ticket implements TicketPricing {
    private int ticketId;
    private Customer customer;
    private Showtime showtime;
    private Seat seat;
    private double price;
    private boolean isPaid;
    private boolean isCancelled;

    public Ticket(int ticketId, Customer customer, Showtime showtime, Seat seat) {
        this.ticketId = ticketId;
        this.customer = customer;
        this.showtime = showtime;
        this.seat = seat;
        this.price = calculatePrice();
        this.isPaid = false;
        this.isCancelled = false;
    }

    public int getTicketId() {
        return ticketId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Showtime getShowtime() {
        return showtime;
    }

    public Seat getSeat() {
        return seat;
    }

    public double getPrice() {
        return price;
    }

    public boolean isPaid() {
        return isPaid;
    }

    public boolean isCancelled() {
        return isCancelled;
    }

    public void setPaid(boolean paid) {
        isPaid = paid;
    }

    public void setCancelled(boolean cancelled) {
        isCancelled = cancelled;
    }

    @Override
    public double calculatePrice() {
        return BASE_TICKET_PRICE;
    }

    public void displayTicket() {
        System.out.println("\n--- TICKET DETAILS ---");
        System.out.println("Ticket ID: " + ticketId);
        System.out.println("Customer: " + customer.getUsername());
        System.out.println("Movie: " + showtime.getMovie().getTitle());
        System.out.println("Date: " + showtime.getDate());
        System.out.println("Start Time: " + showtime.getStartTime());
        System.out.println("End Time: " + showtime.getEndTime());
        System.out.println("End Date: " + showtime.getEndDateTime().toLocalDate());
        System.out.println("Seat: " + seat.getSeatNumber());
        System.out.println("Price: " + price + " birr");
        System.out.println("Payment: " + (isPaid ? "Paid" : "Unpaid"));
        System.out.println("Status: " + (isCancelled ? "Cancelled" : "Active"));
    }
}
