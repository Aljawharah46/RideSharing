public class PrivateRide extends Ride implements IPrivateRide {

    private final IRider rider;

    //constructor
    public PrivateRide(int rideId, String pickupLocation, String dropoffLocation, ITimeSlot timeSlot, IRider rider, IDriver driver) {
        super(rideId, pickupLocation, dropoffLocation, timeSlot, driver);
        this.rider = rider;
    }

    //getter
    @Override
    public IRider getRider() {
        return rider;
    }

    //checks if the rider's id matches
    @Override
    public boolean hasRider(int riderId) {
        return rider != null && rider.getId() == riderId;
    }

    //returns private ride's info
    @Override 
    public String toString() {
        return super.toString() + ", Rider: " + (rider != null ? rider.getName() : "None");
    }
}
