
public abstract class Person implements IPerson {
	private final int Id; // The ID cannot be changed after construction
	private final String name;
	private String phoneNumber;
	private IBST<ITimeSlot, IRide> schedule;

	// Initializes the shared person information and validates the phone number
	public Person(int Id, String n, String pn) {
		this.Id = Id;
		name = n;
		setPhoneNumber(pn);
		schedule = new BST<ITimeSlot, IRide>();
	}

	public int getId() { // Returns the unique ID of this person.
		return Id;
	}

	public String getName() { // Returns the full name of this person.
		return name;
	}

	// Returns the phone number of this person.
	public String getPhoneNumber() { 
		return phoneNumber;
	}

	// Sets the phone number; throws IllegalArgumentException unless it is exactly
	// 10 digits.
	@Override
	public void setPhoneNumber(String phoneNumber) throws IllegalArgumentException {
		if (phoneNumber != null && phoneNumber.length() == 10) {
			// Check that every character is a digit
			for (int i = 0; i < phoneNumber.length(); i++) {
				char phoneChar = phoneNumber.charAt(i);
				if (phoneChar < '0' || phoneChar > '9')
					throw new IllegalArgumentException("Phone number must contain exactly 10 digits.");
			}
			// Update the phone number only after validation succeeds
			this.phoneNumber = phoneNumber;

		} else
			throw new IllegalArgumentException("Phone number must contain exactly 10 digits.");
	}

	// Returns this person's rides (as a rider or as the driver) in a BST keyed by
	// time slot.
	@Override
	public IBST<ITimeSlot, IRide> getSchedule() {
		return schedule;
	}

	// Returns a formatted string describing this person.
	@Override
	public String toString() {
		return "ID : " + Id + " Name : " + name + "\nPhone number : " + phoneNumber + "\nNumber of rides : "
				+ schedule.size();
	}

}
