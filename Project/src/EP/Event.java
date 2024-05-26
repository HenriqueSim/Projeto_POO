package EP;

import java.lang.Comparable;

public abstract class Event implements Comparable<IEvent> , IEvent{

    private double timestamp;

    public Event(double timestamp){
        this.timestamp = timestamp;
    }

    public double getTimestamp(){
        return this.timestamp;
    }

    public void setTimestamp(double timestamp){
        this.timestamp = timestamp;
    }

    public abstract void execute();

    @Override
    public int compareTo(IEvent other) {
        return Double.compare(this.timestamp, ((Event)other).getTimestamp());
    }
    
}
