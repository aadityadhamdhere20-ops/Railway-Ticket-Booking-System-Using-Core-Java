package ticketBooking;

public class Train {
	private Passengers[] seats;

	// Always ensure seats is initialized to a valid array
	public Train(int numberOfSeats) {
		if (numberOfSeats <= 0) {
			// Use default 10 seats if invalid size provided
			System.out.println("Warning: invalid seat count (" + numberOfSeats + "). Defaulting to 10 seats.");
			numberOfSeats = 10;
		}
		seats = new Passengers[numberOfSeats];
	}

	// helpful getter for debugging / UI
	public int getTotalSeats() {
		return seats == null ? 0 : seats.length;
	}

	private void ensureSeats() {
		if (seats == null) {
			// defensive: initialize to default so methods don't NPE
			seats = new Passengers[10];
			System.out.println("Warning: seats array was null — reinitialized to size 10.");
		}
	}

	public void showAvailableSeats() {
		ensureSeats();
		System.out.print("Available seats: ");
		boolean any = false;
		for (int i = 0; i < seats.length; i++) {
			if (seats[i] == null) {
				System.out.print((i + 1) + " ");
				any = true;
			}
		}
		if (!any)
			System.out.print("None");
		System.out.println();
	}

	public void bookSeat(String name, int age, int seatNumber) throws SeatNotAvailableException {
		ensureSeats();
		if (seatNumber < 1 || seatNumber > seats.length) {
			throw new SeatNotAvailableException("Invalid seat number: " + seatNumber);
		}
		int idx = seatNumber - 1;
		if (seats[idx] != null) {
			throw new SeatNotAvailableException("Seat " + seatNumber + " is already booked.");
		}
		seats[idx] = new Passengers(name, age, seatNumber);
	}

	public void cancelSeat(int seatNumber) throws SeatNotAvailableException {
		ensureSeats();
		if (seatNumber < 1 || seatNumber > seats.length) {
			throw new SeatNotAvailableException("Invalid seat number: " + seatNumber);
		}
		int idx = seatNumber - 1;
		if (seats[idx] == null) {
			throw new SeatNotAvailableException("Seat " + seatNumber + " is not booked yet.");
		}
		seats[idx] = null;
	}

	public void displayBookedTickets() {
		ensureSeats();
		boolean any = false;
		System.out.println("Booked tickets:");
		for (int i = 0; i < seats.length; i++) {
			if (seats[i] != null) {
				System.out.println(seats[i].toString());
				any = true;
			}
		}
		if (!any)
			System.out.println("No tickets booked yet.");
	}
}
