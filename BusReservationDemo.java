class BusReservation {
    private int availableSeats;

    public BusReservation(int totalSeats) {
        this.availableSeats = totalSeats;
    }

    // 1. UNSYNCHRONIZED METHOD: Prone to Race Condition
    public void bookSeatUnsynchronized(String customerName, int seatsRequested) {
        System.out.println(customerName + " is checking seat availability...");

        if (availableSeats >= seatsRequested) {
            System.out.println(customerName + " found " + availableSeats + " seat(s) available. Proceeding to book...");

            // Simulate network/processing delay so threads interleave and cause a race condition
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            availableSeats -= seatsRequested;
            System.out.println("SUCCESS: " + customerName + " booked " + seatsRequested + " seat(s). Remaining seats: " + availableSeats);
        } else {
            System.out.println("FAILED: Sorry " + customerName + ", not enough seats available. Remaining seats: " + availableSeats);
        }
    }

    // 2. SYNCHRONIZED METHOD: Thread-Safe Access
    public synchronized void bookSeatSynchronized(String customerName, int seatsRequested) {
        System.out.println(customerName + " is checking seat availability...");

        if (availableSeats >= seatsRequested) {
            System.out.println(customerName + " found " + availableSeats + " seat(s) available. Proceeding to book...");

            // Even with a delay, no other thread can enter this method until the current thread finishes
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            availableSeats -= seatsRequested;
            System.out.println("SUCCESS: " + customerName + " booked " + seatsRequested + " seat(s). Remaining seats: " + availableSeats);
        } else {
            System.out.println("FAILED: Sorry " + customerName + ", not enough seats available. Remaining seats: " + availableSeats);
        }
    }
}

class CustomerThread extends Thread {
    private BusReservation reservationSystem;
    private String customerName;
    private int seatsToBook;
    private boolean useSync;

    public CustomerThread(BusReservation reservationSystem, String customerName, int seatsToBook, boolean useSync) {
        this.reservationSystem = reservationSystem;
        this.customerName = customerName;
        this.seatsToBook = seatsToBook;
        this.useSync = useSync;
    }

    @Override
    public void run() {
        if (useSync) {
            reservationSystem.bookSeatSynchronized(customerName, seatsToBook);
        } else {
            reservationSystem.bookSeatUnsynchronized(customerName, seatsToBook);
        }
    }
}

public class BusReservationDemo {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== PART 1: WITHOUT SYNCHRONIZATION (Race Condition) ===");
        // Only 1 seat is available, but 2 customers try to book it at the exact same time
        BusReservation bus1 = new BusReservation(1);

        CustomerThread c1 = new CustomerThread(bus1, "Customer A", 1, false);
        CustomerThread c2 = new CustomerThread(bus1, "Customer B", 1, false);

        c1.start();
        c2.start();

        // Wait for both threads to finish before starting Part 2
        c1.join();
        c2.join();

        System.out.println("\n=== PART 2: WITH SYNCHRONIZATION (Thread-Safe) ===");
        // Reset with 1 available seat and use the synchronized method
        BusReservation bus2 = new BusReservation(1);

        CustomerThread c3 = new CustomerThread(bus2, "Customer C", 1, true);
        CustomerThread c4 = new CustomerThread(bus2, "Customer D", 1, true);

        c3.start();
        c4.start();

        c3.join();
        c4.join();
    }
}
