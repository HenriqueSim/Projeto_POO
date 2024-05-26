package EP;

public abstract class Event implements Comparable<IEvent>{

    private double timestamp;

    public Event(int timestamp){
        setTimestamp(timestamp);
    }

    void setTimestamp(double timestamp) {
        this.timestamp = timestamp;
    }
    public double getTimestamp(){
        return this.timestamp;
    }


    @Override  // to be used in PriorityQueue
    public int compareTo(Event other) {
        return Integer.compare(getTimestamp(), other.getTimestamp());
    }
    
    public abstract void execute();
    
}
