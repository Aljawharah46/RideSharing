public abstract class Ride implements IRide {
    private final int rideId;
    private final String pickupLocation;
    private final String dropoffLocation;
    private final IDriver driver;
    private final ITimeSlot timeSlot;

    //constructor
    public Ride(int rideId, String pickupLocation, String dropoffLocation, ITimeSlot timeSlot, IDriver driver) {
        this.rideId = rideId;
        this.pickupLocation = pickupLocation;
        this.dropoffLocation = dropoffLocation;
        this.timeSlot = timeSlot;
        this.driver = driver;
    }

    //getters
    @Override
    public int getRideId() {
        return rideId;
    }

    @Override
    public String getPickupLocation() {
        return pickupLocation;
    }

    @Override
    public String getDropoffLocation() {
        return dropoffLocation;
    }

    @Override
    public ITimeSlot getTimeSlot() {
        return timeSlot;
    }

    @Override
    public IDriver getDriver() {
        return driver;
    }


    //checks if a rider is part of the ride
    @Override
    public abstract boolean hasRider(int riderId);
    
    //compares rides by ride id
    @Override
    public int compareTo(IRide other) {
        if(this.rideId < other.getRideId()) {
            return -1; //this ride has a smaller id
        } 
        else if(this.rideId > other.getRideId()) {
            return 1; //this ride has a bigger id
        } 
        else {
            return 0; //same id
        }
    }

    //returns ride info
    @Override
    public String toString() {
        return String.format("Ride ID: %d, Pickup: %s at %s, Dropoff: %s at %s, Driver: %s",
                rideId, pickupLocation, timeSlot.getStart().format(), dropoffLocation, timeSlot.getEnd().format(),
                driver != null ? driver.getName() : "No driver assigned");
    }

}