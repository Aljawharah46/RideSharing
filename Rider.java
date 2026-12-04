
public class Rider extends Person implements IRider {
	private String email;
	private String homeCity;

	// Initializes the shared person information and rider details
	public Rider(int Id, String name, String email, String phoneNumber, String homeCity) {
		super(Id, name, phoneNumber);
		this.email = email;
		this.homeCity = homeCity;
	}

	// Returns the rider's email address
	public String getEmail() {
		return email;
	}

	// Returns the rider's home city
	public String getHomeCity() {
		return homeCity;
	}

	// Compares rider IDs: negative if smaller, zero if equal, positive if larger
	@Override
	public int compareTo(IRider other) {
		if (other.getId() > this.getId())
			return -1;
		else if (other.getId() == this.getId())
			return 0;
		else
			return 1;
	}

	// Adds rider details to the information returned by Person
	public String toString() {
		return "Rider " + super.toString() + "\nEmail : " + email + "\nHome city address : " + homeCity;
	}

}
