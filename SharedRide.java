
public class SharedRide extends Ride implements ISharedRide {

    private final IBST<Integer, IRider> participants;

    //constructor
    public SharedRide(int rideId, String pickupLocation, String dropoffLocation, ITimeSlot timeSlot, IDriver driver) {
        super(rideId, pickupLocation, dropoffLocation, timeSlot, driver);
        this.participants = new BST<Integer, IRider>();
    }

    //returns participants list
    @Override 
    public LinkedList<IRider> getParticipants() {
        return participants.inOrder();
    }

    //checks if there are no participants in the ride
    @Override
    public boolean isEmpty(){
        return participants.empty();
    }

    //searches for a rider by id
    @Override 
    public boolean hasRider(int riderId){
    return participants.findKey(riderId);
    }

    //adds a rider if not already in the ride
    @Override 
    public boolean addParticipant(IRider rider){

        if(rider == null)
            return false;

            return participants.insert(rider.getId(), rider);
    }

    //removes a particpant by their id
    @Override
    public boolean removeParticipantById(int riderId){

        return participants.removeKey(riderId);
    }
    
    //returns ride details and participants 
    @Override
    public String toString() {
        String result = super.toString() + ", Participants: ";
        LinkedList<IRider> list=participants.inOrder();
        if (list.empty()) {
            return result + "None";
        }

        list.findFirst();

        while (!list.last()) {
            result += list.retrieve().getName() + ", ";
            list.findNext();
        }

        result += list.retrieve().getName();

        return result;
    }
}