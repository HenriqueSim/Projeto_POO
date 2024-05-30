package DSS;

import EP.Event;
import EP.IEvent;
import java.util.PriorityQueue;

//Implements Pending Event Container using Singleton pattern

public class Pec {
    private double maxSimTime;
    private int executedEvents;

    private static Pec instance;
    
    // PriorityQueue to hold pending events
    private PriorityQueue<IEvent> pendingEvents;
    
    //Constructor
    private Pec() {
    	pendingEvents = new PriorityQueue<>();
    }
    
	// Public method to get access to instance
    public static Pec getInstance() {
    	if (instance == null) {
    		instance = new Pec();
    	}
    	return instance;
    }

    //
    public void setMaxSimTime(double maxSimTime){
        this.maxSimTime=maxSimTime;
    }
    
    //Add event
    public void addEvent(IEvent event) {
        if (((Event) event).getTimestamp() <= maxSimTime){
    	    pendingEvents.offer(event);
        }
        
    }
    
    //Next event
    public IEvent nextEvent() {
        this.executedEvents++;
    	return pendingEvents.poll();
    }
    
    //Remove event
    public void removeEvent(IEvent event) {
        pendingEvents.remove(event);
    }

    public void peekEvent(){
        System.out.println("Event at top of Pec:" + pendingEvents.peek());
    }
    
    //Check if there are pending events
    public boolean hasPendingEvents() {
    	return !pendingEvents.isEmpty();
    }

    public int getNumberExecutedEvents(){
        return this.executedEvents;
    }
    
}
