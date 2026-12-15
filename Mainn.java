import java.util.Scanner;

class SeatAlreadyBookedException extends Exception {
    SeatAlreadyBookedException(String s) {
        super(s);
    }
}

class Reservation {
    boolean seats[] = new boolean[5];

    void reserve(int n) throws SeatAlreadyBookedException {

        if (n < 1 || n > 5)
            throw new ArrayIndexOutOfBoundsException();

        if (seats[n-1])
            throw new SeatAlreadyBookedException("Seat Already Booked");

        seats[n-1] = true;
        System.out.println("Booking Successful");
    }
}

public class Mainn {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Reservation r = new Reservation();

        for (int i = 1; i <= 2; i++) {
            try {
                System.out.print("Enter seat number: ");
                int n = Integer.parseInt(sc.nextLine());
                r.reserve(n);
            }
            catch (NumberFormatException e) {
                System.out.println("Invalid Input");
            }
            catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Invalid Seat Number");
            }
            catch (SeatAlreadyBookedException e) {
                System.out.println(e.getMessage());
            }
            finally {
                System.out.println("Transaction Completed");
            }
        }
    }
}