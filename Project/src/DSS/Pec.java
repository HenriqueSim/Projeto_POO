package DSS;

import java.util.PriorityQueue;

/**
 * The Pec (Pending Event Container) class implements a singleton design pattern to manage a priority queue of {@link DSS.IEvent IEvent} interfaces
 * for discrete time event simulations. It maintains the maximum simulation time, the number
 * of executed events, and a priority queue of pending events.
 * 
 * Since PEC is implemented using a priority queue of IEvent, classes that implement IEvent must have a compareTo method for correct sorting
 */
public class Pec {
    private double maxSimTime;
    private int executedEvents;

    private static Pec instance;
    
    // PriorityQueue to hold pending events
    private PriorityQueue<IEvent> pendingEvents;
    
    private Pec() {
        pendingEvents = new PriorityQueue<>();
    }
    
    /**
     * Provides access to the singleton instance of the Pec class.
     *
     * @return the singleton instance of Pec
     */
    public static Pec getInstance() {
        if (instance == null) {
            instance = new Pec();
        }
        return instance;
    }

    /**
     * Sets the maximum simulation time.
     *
     * @param maxSimTime the maximum simulation time
     */
    public void setMaxSimTime(double maxSimTime){
        this.maxSimTime = maxSimTime;
    }
    
    /**
     * Adds an event to the PEC if its timestamp is less than or equal to the maximum simulation time.
     *
     * @param event the event to add
     */
    public void addEvent(IEvent event) {
        if (((Event) event).getTimestamp() <= maxSimTime) {
            pendingEvents.offer(event);
        }
    }
    
    /**
     * Retrieves and removes the next event from the PEC.
     * Increments the count of executed events.
     *
     * @return the next event, or null if the queue is empty
     */
    public IEvent nextEvent() {
        this.executedEvents++;
        return pendingEvents.poll();
    }
    
    /**
     * Removes a specified event from the PEC.
     *
     * @param event the event to remove
     */
    public void removeEvent(IEvent event) {
        pendingEvents.remove(event);
    }

    /**
     * Retrieves the event at the top of the PEC.
     *
     * @return the next event, or null if the queue is empty
     */
    public IEvent peekEvent() {
        return pendingEvents.peek();
    }
    
    /**
     * Checks if there are any pending events in the PEC.
     *
     * @return true if there are pending events, otherwise false
     */
    public boolean hasPendingEvents() {
        return !pendingEvents.isEmpty();
    }

    /**
     * Retrieves the number of executed events.
     *
     * @return the number of executed events
     */
    public int getNumberExecutedEvents() {
        return this.executedEvents;
    }
}
