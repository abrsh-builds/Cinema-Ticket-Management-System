
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class Showtime {
    private int showtimeId;
    private Movie movie;
    private String date;
    private String startTime;
    private ArrayList<Seat> seats;

    public Showtime(int showtimeId, Movie movie, String date, String startTime) {
        this.showtimeId = showtimeId;
        this.movie = movie;
        this.date = date;
        this.startTime = startTime;

        seats = new ArrayList<>();

        String[] rows = {
            "A", "B", "C", "D", "E",
            "F", "G", "H", "I", "J"
        };
        int seatId = 1;

        for (String row : rows) {
            for (int i = 1; i <= 10; i++) {
                seats.add(new Seat(seatId++, row + i));
            }
        }
    }

    public int getShowtimeId() {
        return showtimeId;
    }

    public Movie getMovie() {
        return movie;
    }

    public String getDate() {
        return date;
    }

    public String getStartTime() {
        return startTime;
    }

    public LocalDateTime getStartDateTime() {
        return LocalDateTime.of(LocalDate.parse(date), LocalTime.parse(startTime));
    }

    public LocalDateTime getEndDateTime() {
        return getStartDateTime().plusMinutes(movie.getDuration());
    }

    public String getEndTime() {
        return getEndDateTime().toLocalTime().toString();
    }

    public ArrayList<Seat> getSeats() {
        return seats;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public Seat findSeat(String seatNumber) {
        for (Seat seat : seats) {
            if (seat.getSeatNumber().equalsIgnoreCase(seatNumber)) {
                return seat;
            }
        }
        return null;
    }

    public int getAvailableSeatsCount() {
        int count = 0;

        for (Seat seat : seats) {
            if (!seat.isBooked()) {
                count++;
            }
        }

        return count;
    }

    public void displaySeats() {
        System.out.println("\n--- SEAT AVAILABILITY ---");

        for (int i = 0; i < seats.size(); i++) {
            Seat seat = seats.get(i);

            System.out.print(
                seat.getSeatNumber() + ": " +
                (seat.isBooked() ? "Occupied" : "Available") + " | "
            );

            if ((i + 1) % 10 == 0) {
                System.out.println();
            }
        }

        System.out.println("Total Seats: " + seats.size());
        System.out.println("Available Seats: " + getAvailableSeatsCount());
    }

    public void displayShowtime() {
        System.out.println("Showtime ID: " + showtimeId);
        System.out.println("Movie: " + movie.getTitle());
        System.out.println("Date: " + date);
        System.out.println("Start Time: " + startTime);
        System.out.println("End Time: " + getEndTime());
        System.out.println("End Date: " + getEndDateTime().toLocalDate());
        System.out.println("Total Seats: " + seats.size());
        System.out.println("Available Seats: " + getAvailableSeatsCount());
    }
}
