package DSS;

import java.util.PriorityQueue;

import EP.Event;

//Implements Pending Event Container using Singleton pattern

public class Pec {

    private static Pec instance;
    
    // PriorityQueue to hold pending events
    private PriorityQueue<Event> pendingEvents;
    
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
    
    //Add event
    public void addEvent(Event event) {
    	pendingEvents.offer(event);
    }
    
    //Next event
    public Event nextEvent() {
    	return pendingEvents.poll();
    }
    
    //Check if there are pending events
    public boolean hasPendingEvents( ) {
    	return !pendingEvents.isEmpty();
    }
    
}
