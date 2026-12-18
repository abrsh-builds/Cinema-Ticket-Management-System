
public class Seat {
    private int seatId;
    private String seatNumber;
    private boolean isBooked;

    public Seat(int seatId, String seatNumber) {
        this.seatId = seatId;
        this.seatNumber = seatNumber;
        this.isBooked = false;
    }

    public int getSeatId() {
        return seatId;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public boolean isBooked() {
        return isBooked;
    }

    public void setBooked(boolean booked) {
        isBooked = booked;
    }

    public void displaySeat() {
        System.out.println("Seat: " + seatNumber);
        System.out.println("Status: " + (isBooked ? "Occupied" : "Available"));
    }
}
