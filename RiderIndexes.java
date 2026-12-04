
public class RiderIndexes {
	private IBST<Integer, IRider> byId;
	private IBST<String, IBST<Integer, IRider>> byName;
	private IBST<String, IBST<Integer, IRider>> byCity;

	public RiderIndexes() {
		byId = new BST<Integer, IRider>();
		byName = new BST<String, IBST<Integer, IRider>>();
		byCity = new BST<String, IBST<Integer, IRider>>();
	}

	public boolean add(IRider rider) {
		if (byId.findKey(rider.getId())) // ID must be unique
			return false;

		byId.insert(rider.getId(), rider); // Insert into the ID index

		// Insert into the name index
		if (byName.findKey(rider.getName())) // Add the rider to the inner tree; if name exists
			byName.retrieve().insert(rider.getId(), rider);
		else { // New name
			IBST<Integer, IRider> temp = new BST<Integer, IRider>();
			temp.insert(rider.getId(), rider);
			byName.insert(rider.getName(), temp);
		}

		// Insert into the home city index
		if (byCity.findKey(rider.getHomeCity())) // Add the rider to the inner tree; if city exists
			byCity.retrieve().insert(rider.getId(), rider);
		else { // New city
			IBST<Integer, IRider> temp = new BST<Integer, IRider>();
			temp.insert(rider.getId(), rider);
			byCity.insert(rider.getHomeCity(), temp);
		}
		return true;
	}

	public IRider findById(int id) {
		if (byId.findKey(id)) // ID exists
			return byId.retrieve();
		return null; // ID not found
	}

//Return the riders whose full name matches 
	public LinkedList<IRider> findByName(String name) {
		if (byName.findKey(name)) // Name exists
			return byName.retrieve().inOrder();
		return new LinkedList<IRider>(); // Empty list is returned when name is not found
	}

//Return the riders from the same home city
	public LinkedList<IRider> findByCity(String city) {
		if (byCity.findKey(city)) // City exists
			return byCity.retrieve().inOrder();
		return new LinkedList<IRider>(); // Empty list is returned when city is not found
	}

//Returns all riders sorted by ID 
	public LinkedList<IRider> getAll() {
		return byId.inOrder();
	}

	public boolean remove(int id) {
		if (!byId.findKey(id)) // Rider is not in the index
			return false;
		IRider rider = byId.retrieve();

		byId.removeKey(id);

		// Remove from the name index
		if (byName.findKey(rider.getName())) {
			IBST<Integer, IRider> temp = byName.retrieve();
			temp.removeKey(id);
			if (temp.empty())
				byName.removeKey(rider.getName());
		}
		// Remove from the home city index
		if (byCity.findKey(rider.getHomeCity())) {
			IBST<Integer, IRider> temp = byCity.retrieve();
			temp.removeKey(id);
			if (temp.empty()) // No riders left
				byCity.removeKey(rider.getHomeCity());
		}
		return true;
	}

	public int nbKeyCompById(int id) {
		return byId.nbKeyComp(id);}

	// Return the size of each index
	public int sizeById() {
		return byId.size();
	}

	public int sizeByName() {
		return byName.size();
	}

	public int sizeByCity() {
		return byCity.size();
	}

	// Return the height of each index
	public int heightById() {
		return byId.height();
	}

	public int heightByName() {
		return byName.height();
	}

	public int heightByCity() {
		return byCity.height();
	}

}
