package EP;

import DSS.*;


/**
 * The {@code Mutate} class represents a mutation operator in the population.
 * It provides constructors to create a mutation operator with a specified individual and death timestamp
 * and methods to get and set the attributes of the mutation operator.
 * <p>
 * Constructors:
 * <ul>
 *     <li>{@link #Mutate(double, Individual, double)}: creates a mutation operator with the specified timestamp, individual, and death timestamp</li>
 *     <li>{@link #Mutate(double, Individual)}: creates a mutation operator with the specified timestamp and individual</li>
 * </ul>
 * </p>
 * Methods:
 * <ul>
 *    <li>{@link #execute()}: executes the mutation operator</li>
 *    <li>{@link #setIndividual(Individual)}: sets the individual of the mutation operator</li>
 *    <li>{@link #getIndividual()}: returns the individual of the mutation operator</li>
 * </ul>
 * </ul>
 * <p>
 * </p>
 */
public class Mutate extends Event{

    private Individual individual;
    private double deathTimeStamp;

    /**
     * Creates a mutation operator with the specified timestamp, individual, and death timestamp.
     *
     * @param timestamp the timestamp of the mutation operator
     * @param individual the individual of the mutation operator
     * @param deathTimeStamp the death timestamp of the mutation operator
     */
    public Mutate(double timestamp, Individual individual, double deathTimeStamp){
        super(timestamp);
        this.deathTimeStamp = deathTimeStamp;
        setIndividual(individual);
    }

    /**
     * Creates a mutation operator with the specified timestamp and individual.
     *
     * @param timestamp the timestamp of the mutation operator
     * @param individual the individual of the mutation operator
     */
    public Mutate(double timestamp, Individual individual) {
        super(timestamp);
        setIndividual(individual);
    }

    /**
     * Sets the individual of the mutation operator.
     *
     * @param individual the individual of the mutation operator
     */
    void setIndividual(Individual individual) {
        this.individual = individual;
    }

    /**
     * Returns the individual of the mutation operator.
     *
     * @return the individual of the mutation operator
     */
    Individual getIndividual() {
        return this.individual;
    }

    /**
     * Executes the mutation operator.
     * It mutates the individual and calculates a new mutation.
     * If the new mutation timestamp is before the death timestamp, it adds the new mutation to the PEC.
     * It also notifies the population that an individual has been changed, for the population.
     */
    @Override
    public void execute(){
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
