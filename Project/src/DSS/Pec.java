package DSS;

import EP.IEvent;
import EP.Event;
import java.util.PriorityQueue;

//Implements Pending Event Container using Singleton pattern

public class Pec {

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
    
    //Add event
    public void addEvent(IEvent event) {
    	pendingEvents.offer(event);
    }
    
    //Next event
    public IEvent nextEvent() {
    	return pendingEvents.poll();
    }
    
    //Check if there are pending events
    public boolean hasPendingEvents( ) {
    	return !pendingEvents.isEmpty();
    }
    
}
