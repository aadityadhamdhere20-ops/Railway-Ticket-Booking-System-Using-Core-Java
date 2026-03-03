package ticketBooking;

public class Passengers {

	private String name;
	private int age;
	private int seatNumber;

	public Passengers(String name, int age, int seatNunmber) {
		super();
		this.name = name;
		this.age = age;
		this.seatNumber = seatNumber;
	}

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	public int getSeatNumber() {
		return seatNumber;
	}

	@Override
	public String toString() {
		return "Seat " + seatNumber + " -> " + name + " (Age: " + age + ")";
	}
}
