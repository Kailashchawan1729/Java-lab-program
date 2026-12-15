class SeatAlreadyBookedException extends Exception {
    SeatAlreadyBookedException(String message) {
        super(message);
    }
}

class Reservation {
    boolean[] bookedSeats = new boolean[6]; // Seats 1 to 5

    void reserveSeat(int seatNumber)
            throws SeatAlreadyBookedException {
        if (seatNumber < 1 || seatNumber > 5) {
            throw new IllegalArgumentException("Seat number must be 1 to 5.");
        }

        if (bookedSeats[seatNumber]) {
            throw new SeatAlreadyBookedException("Seat is already booked.");
        }

        bookedSeats[seatNumber] = true;
        System.out.println("Seat " + seatNumber + " reserved.");
    }
}

public class ReservationDemo {
    public static void main(String[] args) {
        Reservation r = new Reservation();
        java.util.Scanner input = new java.util.Scanner(System.in);

        try {
            System.out.print("Enter seat number (1-5): ");
            int seat = input.nextInt();

            r.reserveSeat(seat);
            r.reserveSeat(seat); // Demonstrates already-booked error
        } catch (java.util.InputMismatchException e) {
            System.out.println("Please enter a whole number.");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid seat number: " + e.getMessage());
        } catch (SeatAlreadyBookedException e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Reservation transaction completed.");
            input.close();
        }
    }
}