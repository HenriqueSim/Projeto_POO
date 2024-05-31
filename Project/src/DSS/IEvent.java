package DSS;
/**
 * The IEvent interface defines the structure for events in a discrete time event simulation.
 * It extends the Comparable interface so that events can be ordered based on their timestamps.
 */
public interface IEvent extends Comparable<IEvent> {

    /**
     * Compares this event with another event for order.
     * This method provides the basis for sorting events based on their timestamps.
     *
     * @param event the event to be compared
     * @return a negative integer, zero, or a positive integer as this event is less than,
     *         equal to, or greater than the specified event
     */
    @Override
    public int compareTo(IEvent event);

    /**
     * Executes the event. This method is intended to be implemented by classes
     * that define the actual functionality of the event.
     */
    public void execute();
}