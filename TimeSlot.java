public class TimeSlot implements ITimeSlot{
    private final IDateTime start;
    private final IDateTime end;

    public TimeSlot(IDateTime start, IDateTime end){
        if(start==null || end==null || start.compareTo(end)>=0)
            throw new IllegalArgumentException("start must be before the end");
        this.start=start;
        this.end=end;
    }

    @Override 
    public IDateTime getStart(){
        return start;
    }

    @Override 
    public IDateTime getEnd(){
        return end;
    }

     // Returns a negative value if this slot ends at or before other starts, a positive value
    // if this slot starts at or after other ends, and 0 if the two slots overlap.

    @Override
    public int compareTo(ITimeSlot other){
        if(end.compareTo(other.getStart())<=0)
            return -1;
        if(start.compareTo(other.getEnd())>=0)
            return 1;
        return 0;
    }
}