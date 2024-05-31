package EP;

import DSS.*;

/**
 * The Mutate class represents a mutation event in an individual of a population simulation.
 * It extends the {@link DSS.Event Event} class and handles the mutation of an individual and 
 * the scheduling of new mutation event.
 */
public class Mutate extends Event {

    private Individual individual;
    private double deathTimeStamp;

    /**
     * Constructs a Mutate event with the specified timestamp, individual, and death timestamp.
     *
     * @param timestamp the time at which the mutation event occurs
     * @param individual the individual associated with the mutation event
     * @param deathTimeStamp the timestamp of the individual's death
     */
    public Mutate(double timestamp, Individual individual, double deathTimeStamp) {
        super(timestamp);
        this.deathTimeStamp = deathTimeStamp;
        setIndividual(individual);
    }

    /**
     * Constructs a Mutate event with the specified timestamp and individual.
     *
     * @param timestamp the time at which the mutation event occurs
     * @param individual the individual associated with the mutation event
     */
    public Mutate(double timestamp, Individual individual) {
        super(timestamp);
        setIndividual(individual);
    }

    /**
     * Sets the individual associated with this mutation event.
     *
     * @param individual the individual to set
     */
    void setIndividual(Individual individual) {
        this.individual = individual;
    }

    /**
     * Executes the mutation event, mutating the individual and scheduling 
     * a new mutation events if it occurs before the individual's death.
     */
    @Override
    public void execute() {
        Population population = Population.getInstance();
        this.individual.mutate();

        // Calculate new mutation event for the individual
        Pec pec = Pec.getInstance();

        Random_Exp randomM = new Random_Exp(this.individual.calculateMutate(population.sigma));
        Mutate mutate = new Mutate(getTimestamp() + randomM.getRandom(), this.individual);
        if (mutate.getTimestamp() <= this.deathTimeStamp) {
            pec.addEvent(mutate);
            individual.setMutate(mutate);
        }

        // Notify population that an individual has been updated
        population.updatedIndividual(this.individual);
    }
}
