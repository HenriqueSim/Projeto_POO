package DSS;

public abstract class Event implements IEvent{

    private int timestamp;

    public Event(int time){
        this.timestamp = time;
    }

    public abstract void execute();

}
