package ticketBooking;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter number of seats to manage (10-20 recommended): ");
		int n = 10;
		try {
			n = sc.nextInt();
			sc.nextLine();
            if (n <= 0) {
                System.out.println("Invalid number of seats. Defaulting to 10.");
                n = 10;
            }
		} catch (InputMismatchException e) {
			System.out.println("Invalid input. Defaulting to 10 seats.");
			sc.nextLine(); // clear
			n=10;
		}
		Train train = new Train(n);
        System.out.println("DEBUG: Train created with " + train.getTotalSeats() + " seats.");

		while (true) {
			System.out.println("\n--- Railway Ticket Booking ---");
			System.out.println("1. Check available seats");
			System.out.println("2. Book seat");
			System.out.println("3. Cancel seat");
			System.out.println("4. Display booked tickets");
			System.out.println("5. Exit");
			System.out.print("Choose option: ");

			int choice;
			try {
				choice = sc.nextInt();
				sc.nextLine(); // consume newline
			} catch (InputMismatchException e) {
				System.out.println("Enter a valid number.");
				sc.nextLine();
				continue;
			}

			try {
				switch (choice) {
				case 1:
					train.showAvailableSeats();
					break;
				case 2:
					System.out.print("Enter passenger name: ");
					String name = sc.nextLine();
					System.out.print("Enter age: ");
					int age = sc.nextInt();
					System.out.print("Enter seat number to book: ");
					int seatNumber = sc.nextInt();
					sc.nextLine(); // clear
					train.bookSeat(name, age, seatNumber);
					System.out.println("Seat booked successfully.");
					break;
				case 3:
					System.out.print("Enter seat number to cancel: ");
					int cancelNo = sc.nextInt();
					sc.nextLine();
					train.cancelSeat(cancelNo);
					System.out.println("Seat cancelled successfully.");
					break;
				case 4:
					train.displayBookedTickets();
					break;
				case 5:
					System.out.println("Exiting. Goodbye!");
					sc.close();
					System.exit(0);
					break;
				default:
					System.out.println("Invalid option. Choose 1-5.");
				}
			} catch (SeatNotAvailableException e) {
				System.out.println("Error: " + e.getMessage());
			} catch (InputMismatchException e) {
				System.out.println("Invalid input type. Try again.");
				sc.nextLine();
			} catch (Exception e) {
				System.out.println("Unexpected error: " + e.getMessage());
			}
		}
	}

}
