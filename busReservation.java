class BusReservation {
    private boolean seatBooked = false;

    boolean bookSeat(boolean useSynchronization) {
        if (useSynchronization) {
            return bookSynchronized();
        }

        // Unsynchronized: both threads could see the seat as free.
        return book(false);
    }

    private synchronized boolean bookSynchronized() {
        return book(true);
    }

    private boolean book(boolean synchronizedCall) {
        if (seatBooked) return false;

        try {
            Thread.sleep(50); // Makes the race easier to observe
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        }

        seatBooked = true;
        return true;
    }
}

public class busReservation{
    public static void main(String[] args) throws InterruptedException {
        BusReservation bus = new BusReservation();

        Thread c1 = new Thread(() -> System.out.println("Customer 1: " + bus.bookSeat(false)));
        Thread c2 = new Thread(() -> System.out.println("Customer 2: " + bus.bookSeat(false)));

        c1.start();
        c2.start();
        c1.join();
        c2.join();
    }
}