package EP;

import DSS.*;

/**
 * The Reproduce class represents a reproduction event in a population simulation.
 * It extends the {@link DSS.Event Event} class and handles the creation of a new individual and 
 * the scheduling of subsequent events for both the parent and the newly created individual.
 */
public class Reproduce extends Event {

    private Individual individual;
    private double deathTimeStamp;

    /**
     * Constructs a Reproduce event with the specified timestamp, individual, and death timestamp.
     *
     * @param timestamp the time at which the reproduction event occurs
     * @param individual the individual associated with the reproduction event
     * @param deathTimeStamp the timestamp of the individual's death
     */
    public Reproduce(double timestamp, Individual individual, double deathTimeStamp) {
        super(timestamp);
        this.deathTimeStamp = deathTimeStamp;
        setIndividual(individual);
    }

    /**
     * Constructs a Reproduce event with the specified timestamp and individual.
     *
     * @param timestamp the time at which the reproduction event occurs
     * @param individual the individual associated with the reproduction event
     */
    public Reproduce(double timestamp, Individual individual) {
        super(timestamp);
        setIndividual(individual);
    }

    /**
     * Sets the individual associated with this reproduction event.
     *
     * @param individual the individual to set
     */
    void setIndividual(Individual individual) {
        this.individual = individual;
    }

    /**
     * Retrieves the individual associated with this reproduction event.
     *
     * @return the individual associated with this reproduction event
     */
    Individual getIndividual() {
        return this.individual;
    }

    /**
     * Executes the reproduction event, creating a new individual and scheduling 
     * following events: reproductions, death, and mutation.
     */
    @Override
    public void execute() {
        Population population = Population.getInstance();
        Individual newIndividual = new Individual(this.individual, 0);
        Pec pec = Pec.getInstance();

        population.addIndividual(newIndividual);

        // Calculate new reproduce event for the "parent" if it is before death
        Random_Exp randomR0 = new Random_Exp(getIndividual().calculateReproduce(population.ro));
        Reproduce reproduce0 = new Reproduce(getTimestamp() + randomR0.getRandom(), getIndividual());
        if (reproduce0.getTimestamp() <= this.deathTimeStamp) {
            pec.addEvent(reproduce0);
            individual.setReproduce(reproduce0);
        }

        // Schedule death event for the new individual
        Random_Exp randomD = new Random_Exp(newIndividual.calculateDeath(population.mu));
        Death death = new Death(getTimestamp() + randomD.getRandom(), newIndividual);
        pec.addEvent(death);
        newIndividual.setDeath(death);

        // Schedule reproduce event for the new individual
        Random_Exp randomR = new Random_Exp(newIndividual.calculateReproduce(population.ro));
        Reproduce reproduce = new Reproduce(getTimestamp() + randomR.getRandom(), newIndividual, death.getTimestamp());
        if (reproduce.compareTo(death) <= 0) {
            pec.addEvent(reproduce);
            newIndividual.setReproduce(reproduce);
        }

        // Schedule mutate event for the new individual
        Random_Exp randomM = new Random_Exp(newIndividual.calculateMutate(population.sigma));
        Mutate mutate = new Mutate(getTimestamp() + randomM.getRandom(), newIndividual, death.getTimestamp());
        if (mutate.compareTo(death) <= 0) {
            pec.addEvent(mutate);
            newIndividual.setMutate(mutate);
        }
    }
}

