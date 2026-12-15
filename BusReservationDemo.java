class BusReservation {
    boolean booked = false;

    boolean book(boolean sync) {
        if (sync) {
            synchronized (this) {
                if (booked) return false;
                booked = true;
                return true;
            }
        }

        if (booked) return false;
        try {
            Thread.sleep(100); // Makes the race easier to see
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        }
        booked = true;
        return true;
    }
}

public class BusReservationDemo {
    static void run(boolean sync) throws InterruptedException {
        BusReservation bus = new BusReservation();

        Runnable customer = () -> System.out.println(
            Thread.currentThread().getName() +
            (bus.book(sync) ? " booked the seat." : " could not book the seat.")
        );

        Thread t1 = new Thread(customer, "Customer 1");
        Thread t2 = new Thread(customer, "Customer 2");

        t1.start();
        t2.start();
        t1.join();
        t2.join();
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("Without synchronization:");
        run(false);

        System.out.println("\nWith synchronization:");
        run(true);
    }
}