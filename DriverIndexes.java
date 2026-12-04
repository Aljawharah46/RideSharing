
public class DriverIndexes {
	private IBST<Integer, IDriver> byId;
	private IBST<String, IDriver> byPlate;
	private IBST<VehicleType, IBST<Integer, IDriver>> byType;

	public DriverIndexes() {
		byId = new BST<Integer, IDriver>();
		byPlate = new BST<String, IDriver>();
		byType = new BST<VehicleType, IBST<Integer, IDriver>>();
	}

	public boolean add(IDriver driver) {
		if (byId.findKey(driver.getId())) // ID must be unique
			return false;
		if (byPlate.findKey(driver.getVehiclePlate())) // Vehicle plate must be unique
			return false;

		byId.insert(driver.getId(), driver);
		byPlate.insert(driver.getVehiclePlate(), driver); // Insert into the plate index

		// Insert into the vehicle type index
		if (byType.findKey(driver.getVehicleType())) // Add the driver to the inner tree; if type exists
			byType.retrieve().insert(driver.getId(), driver);
		else { // New type
			IBST<Integer, IDriver> temp = new BST<Integer, IDriver>();
			temp.insert(driver.getId(), driver);
			byType.insert(driver.getVehicleType(), temp);
		}

		return true;
	}

	public IDriver findById(int id) {
		if (byId.findKey(id)) // ID exists
			return byId.retrieve();
		return null; // ID not found
	}

	public LinkedList<IDriver> findByType(VehicleType type) {
		if (byType.findKey(type)) // Type exists
			return byType.retrieve().inOrder();
		return new LinkedList<IDriver>(); // Empty lists is returned when type does not exist
	}

	// Returns all drivers sorted by ID
	public LinkedList<IDriver> getAll() {
		return byId.inOrder();
	}	

	public boolean remove(int id) {
		if (!byId.findKey(id)) // Driver is not in the index
			return false;
		IDriver driver = byId.retrieve();
		byId.removeKey(id); // Remove from the ID index
		byPlate.removeKey(driver.getVehiclePlate()); // Remove from the plate index

		// Remove from the vehicle type index
		if (byType.findKey(driver.getVehicleType())) {
			IBST<Integer, IDriver> temp = byType.retrieve();
			temp.removeKey(id);
			if (temp.empty())
				byType.removeKey(driver.getVehicleType());
		}
		return true;
	}

	// Return the size of each index
	public int sizeById() {
		return byId.size();
	}

	public int sizeByPlate() {
		return byPlate.size();
	}

	public int sizeByType() {
		return byType.size();
	}

	// Return the height of each index
	public int heightById() {
		return byId.height();
	}

	public int heightByPlate() {
		return byPlate.height();
	}

	public int heightByType() {
		return byType.height();
	}

}
