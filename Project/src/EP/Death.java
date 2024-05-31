package EP;

import DSS.Event;

/**
 * The Death class represents a death event in a population simulation.
 * It extends the {@link DSS.Event Event} class  and removes an individual from the population
 * when executed.
 */
public class Death extends Event {

    private Individual individual;

    /**
     * Constructs a Death event with the specified timestamp for the specified individual.
     *
     * @param timestamp the time at which the death event occurs
     * @param individual the individual associated with the death event
     */
    public Death(double timestamp, Individual individual) {
        super(timestamp);
        this.individual = individual;
    }

    /**
     * Executes the death event,
     * removes the individual from the population.
     */
    @Override
    public void execute() {
        Population population = Population.getInstance();
        population.removeIndividual(this.individual);
    }
}
