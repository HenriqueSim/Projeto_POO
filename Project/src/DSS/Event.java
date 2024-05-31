package DSS;

/**
 * The Event class represents an abstract event in a discrete time event simulation.
 * It implements the {@link DSS.IEvent IEvent} interface and provides a base implementation for events
 * with a timestamp. Subclasses must implement the execute method.
 */
public abstract class Event implements IEvent {

    private double timestamp;

    /**
     * Constructs an Event with the specified timestamp.
     *
     * @param timestamp the time at which the event occurs
     */
    public Event(double timestamp) {
        this.timestamp = timestamp;
    }

    /**
     * Retrieves the timestamp of the event.
     *
     * @return the timestamp of the event
     */
    public double getTimestamp() {
        return this.timestamp;
    }

    /**
     * Sets the timestamp of the event.
     *
     * @param timestamp the new timestamp for the event
     */
    public void setTimestamp(double timestamp) {
        this.timestamp = timestamp;
    }

    /**
     * Executes the event. This method must be implemented by subclasses to define
     * how the event is actually executed.
     */
    public abstract void execute();

    /**
     * Compares this event with another event for order based on their timestamps.
     *
     * @param other the other event to be compared
     * @return a negative integer, zero, or a positive integer as this event's timestamp
     *         is less than, equal to, or greater than the specified event's timestamp
     */
    @Override
    public int compareTo(IEvent other) {
        return Double.compare(this.timestamp, ((Event) other).getTimestamp());
    }
}
