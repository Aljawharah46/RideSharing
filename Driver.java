
public class Driver extends Person implements IDriver {
	private String vehiclePlate;
	private VehicleType vehicleType;

	// Initializes the shared person information and driver details
	public Driver(int Id, String n, String pn, String vp, VehicleType vt) {
		super(Id, n, pn);
		validatePlate(vp);
		vehicleType = vt;
	}

	// Returns the vehicle plate: 3 uppercase letters followed by 4 digits (e.g.,
	// "ABC1234").
	public String getVehiclePlate() {
		return vehiclePlate;
	}

	// Checks the plate format 3 letters followed by 4 digits and stores it
	// throws IllegalArgumentException for any other format
	private void validatePlate(String vehiclePlate) {
		boolean valid = true;
		if (vehiclePlate != null && vehiclePlate.length() == 7) { // Plate must be exactly 7 characters
			for (int i = 0; i < 3; i++) // First 3 characters must be letters
				if ('A' > vehiclePlate.charAt(i) || 'Z' < vehiclePlate.charAt(i))
					valid = false;
			for (int i = 3; i < 7; i++) // last 4 characters must be digits
				if ('0' > vehiclePlate.charAt(i) || vehiclePlate.charAt(i) > '9')
					valid = false;
			if (!valid)
				throw new IllegalArgumentException("Vehicle plate is not valid");
			else
				this.vehiclePlate = vehiclePlate; // Store the plate only after validation succeeds

		} else
			throw new IllegalArgumentException("Vehicle plate is not valid");
	}

	// Returns the vehicle type.
	public VehicleType getVehicleType() {
		return vehicleType;
	}

	// Compares drivers by ID (negative, zero, or positive).
	public int compareTo(IDriver other) {
		if (other.getId() > this.getId())
			return -1;
		else if (other.getId() == this.getId())
			return 0;
		else
			return 1;
	}

	// Adds driver details to the information returned by Person
	public String toString() {
		return "Driver " + super.toString() + "\nVehicle plate  : " + vehiclePlate + "\nVehicle type : " + vehicleType;
	}

}
