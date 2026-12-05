public class RideIndexes {
    private final IBST<Integer, IRide> byRideIdIndex;
    private final IBST<String, IBST<Integer, IRide>> byPickupLocationIndex;
    private final IBST<IDateTime, IBST<Integer, IRide>> byPickupTimeIndex;

    public RideIndexes() {
        byRideIdIndex = new BST<Integer, IRide>();
        byPickupLocationIndex = new BST<String, IBST<Integer, IRide>>();
        byPickupTimeIndex = new BST<IDateTime, IBST<Integer, IRide>>();
    }

    public boolean addRide(IRide ride) {
        int rideId = ride.getRideId();

        // add the ride to the ride ID BST, if it already exists return false
        if (!byRideIdIndex.insert(rideId, ride)) {
            return false;
        }

        String pickupLocation = ride.getPickupLocation();

        // if location exists, add the ride to the existing BST
        if (byPickupLocationIndex.findKey(pickupLocation)) {
            byPickupLocationIndex.retrieve().insert(rideId, ride);
        }

        // if location does not exist, create a new BST for that location and add the
        // ride
        else {
            IBST<Integer, IRide> ridesAtLocation = new BST<Integer, IRide>();
            ridesAtLocation.insert(rideId, ride);
            byPickupLocationIndex.insert(pickupLocation, ridesAtLocation); // add the new inner BST to the outer BST
                                                                           // with the pickupLocation as the key
        }

        IDateTime pickupTime = ride.getTimeSlot().getStart();

        // if time exists, add the ride to the existing BST
        if (byPickupTimeIndex.findKey(pickupTime)) {
            byPickupTimeIndex.retrieve().insert(rideId, ride);
        }

        // if time does not exist, create a new BST for that time and add the ride
        else {
            IBST<Integer, IRide> ridesAtTime = new BST<Integer, IRide>();
            ridesAtTime.insert(rideId, ride);
            byPickupTimeIndex.insert(pickupTime, ridesAtTime); // add the new inner BST to the outer BST with the
                                                               // pickupTime as the key
        }

        return true;
    }

    public IRide findRideById(int rideId) {
        // search for the ride in the byRideIdIndex BST
        if (byRideIdIndex.findKey(rideId)) {
            return byRideIdIndex.retrieve();
        }
        return null;
    }

    public boolean removeRideById(int rideId) {
        // search for the ride in the byRideIdIndex BST
        IRide ride = findRideById(rideId);
        if (ride == null) {
            return false;
        }

        // remove ride from ID index
        byRideIdIndex.removeKey(rideId);

        // remove ride from pickup location index
        String pickupLocation = ride.getPickupLocation();

        if (byPickupLocationIndex.findKey(pickupLocation)) {
            IBST<Integer, IRide> ridesAtLocation = byPickupLocationIndex.retrieve();
            ridesAtLocation.removeKey(rideId);

            // if there are no more rides at this location, remove the location from the
            // index
            if (ridesAtLocation.empty()) {
                byPickupLocationIndex.removeKey(pickupLocation);
            }
        }

        // remove ride from pickup time index
        IDateTime pickupTime = ride.getTimeSlot().getStart();

        if (byPickupTimeIndex.findKey(pickupTime)) {
            IBST<Integer, IRide> ridesAtTime = byPickupTimeIndex.retrieve();
            ridesAtTime.removeKey(rideId);

            // if there are no more rides at this time, remove the time from the index
            if (ridesAtTime.empty()) {
                byPickupTimeIndex.removeKey(pickupTime);
            }
        }

        // remove the ride's time slot from the driver's schedule
        ITimeSlot timeSlot = ride.getTimeSlot();
        ride.getDriver().getSchedule().removeKey(timeSlot);

        // remove the ride's time slot from the private rider's schedule
        if (ride instanceof IPrivateRide) {
            IRider rider = ((IPrivateRide) ride).getRider();
            rider.getSchedule().removeKey(timeSlot);
        }

        // remove the ride's time slot from all shared ride participants' schedules
        else if (ride instanceof ISharedRide) {
            LinkedList<IRider> participants = ((ISharedRide) ride).getParticipants();

            // remove the time slot from each participant's schedule
            if (!participants.empty()) {
                participants.findFirst();
                while (!participants.last()) {
                    IRider participant = participants.retrieve();
                    participant.getSchedule().removeKey(timeSlot);
                    participants.findNext();
                }
                // remove the time slot from the last participant's schedule
                IRider lastParticipant = participants.retrieve();
                lastParticipant.getSchedule().removeKey(timeSlot);
            }
        }
        return true;
    }

    // returns a list of rides at a specific pickup location, sorted by ride ID
    public LinkedList<IRide> findByPickupLocation(String pickupLocation){
        LinkedList<IRide> ridesAtLocation = new LinkedList<IRide>();

        if(byPickupLocationIndex.findKey(pickupLocation)){
            IBST<Integer, IRide> ridesBST = byPickupLocationIndex.retrieve();
            ridesAtLocation = ridesBST.inOrder();
        }
        return ridesAtLocation;
    }

    //returns a list of riders in a sharedRide by rideId
    public LinkedList<IRider> getSharedRideParticipants(int rideId){
        IRide ride=findRideById(rideId);

        if(ride instanceof ISharedRide){
            return ((ISharedRide) ride).getParticipants();
        }
        return new LinkedList<IRider>();
    }

    //returns all rides, alphabetically by pickup location, then by ride ID
    public LinkedList<IRide> getAllAlphabetically(){
        LinkedList<IRide> allRides=new LinkedList<IRide>();

        //get all pickup locations in alphabetical order, each with a BST of rides at that location
        LinkedList<IBST<Integer, IRide>> locations=byPickupLocationIndex.inOrder();
        if(locations.empty()){
            return allRides;
        }

        locations.findFirst();

        //go through each location and add the rides at that location to the list
        while(true){
            LinkedList<IRide> ridesAtLocation=locations.retrieve().inOrder();

            ridesAtLocation.findFirst();
            while(!ridesAtLocation.last()){
                allRides.insert(ridesAtLocation.retrieve());
                ridesAtLocation.findNext();
            }
            // Insert the last ride at the location
            allRides.insert(ridesAtLocation.retrieve());

            if(locations.last()){
                break;
            }
            locations.findNext();
        }

        return allRides;
    }

    //returns rides that start within a specific time range, sorted by pickup time, then by ride ID
    public LinkedList<IRide> findByPickupTimeRange(IDateTime start, IDateTime end){
        LinkedList<IRide> ridesInRange=new LinkedList<IRide>();

        //get pickup times between the start and end, each with a BST of rides at that time
        LinkedList<IBST<Integer, IRide>> times=byPickupTimeIndex.rangeSearch(start, end);
        if(times.empty()){
            return ridesInRange;
        }

        times.findFirst();

        //go through each time and add the rides at that time to the list
        while(true){
            LinkedList<IRide> ridesAtTime=times.retrieve().inOrder();

            ridesAtTime.findFirst();
            while(!ridesAtTime.last()){
                ridesInRange.insert(ridesAtTime.retrieve());
                ridesAtTime.findNext();
            }
            // Insert the last ride at the time
            ridesInRange.insert(ridesAtTime.retrieve());

            if(times.last()){
                break;
            }
            times.findNext();
        }

        return ridesInRange;
    }

    //removes all rides of a specific driver
    public void removeRidesOfDriver(IDriver driver){
        //keep deleting the first ride until the driver's schedule is empty
        while(!driver.getSchedule().empty()){
            LinkedList<IRide> driverRides=driver.getSchedule().inOrder();
            driverRides.findFirst();
            removeRideById(driverRides.retrieve().getRideId());
        }
    }

    //returns rides of given riders, sorted by ride ID
    public LinkedList<IRide> ridesOfRiders(LinkedList<IRider> riders){
        IBST<Integer, IRide> result=new BST<Integer, IRide>();

        if(riders.empty()){
            return result.inOrder();
        }

        riders.findFirst();
        while(!riders.last()){
            addRides(riders.retrieve(), result);
            riders.findNext();
        }
        //add the last rider's rides
        addRides(riders.retrieve(), result);

        return result.inOrder();
    }
    
    //adds all rides of a given rider to the BST
    private void addRides(IRider rider, IBST<Integer, IRide> result){
        LinkedList<IRide> riderRides=rider.getSchedule().inOrder();
        if(riderRides.empty()){
            return;
        }

        riderRides.findFirst();
        while(!riderRides.last()){
            result.insert(riderRides.retrieve().getRideId(), riderRides.retrieve());
            riderRides.findNext();
        }
        //add the last ride
        result.insert(riderRides.retrieve().getRideId(), riderRides.retrieve());
    }
    
   public void removeRidesOfRider(IRider rider) {
	//Keep handling the first ride until the rider's schedule is empty
	while(!rider.getSchedule().empty())
	{
		LinkedList<IRide> riderRides = rider.getSchedule().inOrder();
		riderRides.findFirst();
		IRide ride = riderRides.retrieve();
		if(ride instanceof IPrivateRide)
			removeRideById(ride.getRideId());
		else { 
			ISharedRide shared = (ISharedRide) ride;
			shared.removeParticipantById(rider.getId());
			rider.getSchedule().removeKey(ride.getTimeSlot());
			if(shared.isEmpty())
				removeRideById(ride.getRideId());
			  } 
	}
}

    //returns number of rides in the ride ID index
    public int sizeById(){
        return byRideIdIndex.size();
    }

    //returns how many different pickup locations there are
    public int sizeByLocation(){
        return byPickupLocationIndex.size();
    }

    //returns how many different pickup times there are
    public int sizeByTime(){
        return byPickupTimeIndex.size();
    }

    //returns the height of the ride ID index
    public int heightById(){
        return byRideIdIndex.height();
    }

    //returns the height of the pickup location index
    public int heightByLocation(){
        return byPickupLocationIndex.height();
    }

    //returns the height of the pickup time index
    public int heightByTime(){
        return byPickupTimeIndex.height();
    }

}
