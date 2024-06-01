package EP;

import DSS.Event;

/**
 * The {@code Individual} class represents an individual in the population.
 * It provides constructors to create an individual with a specified solution
 * and methods to get and set the attributes of the individual.
 * <p>
 * Constructors:
 * <ul>
 *     <li>{@link #Individual(Solution)}: creates an individual with the specified solution</li>
 *     <li>{@link #Individual(Individual, int)}: creates a copy of the individual with the specified mode (0 reproduce, other deep copy) </li>
 * </ul>
 * </p>
 * <p>
 * Attributes:
 * <ul>
 *     <li>{@code solution}: the solution of the individual</li>
 *     <li>{@code comfort}: the comfort of the individual</li>
 *     <li>{@code death}: the event (operator) of the individual's death</li>
 *     <li>{@code reproduce}: the event (operator) of the individual's reproduction</li>
 *     <li>{@code mutate}: the event (operator) of the individual's mutation</li>
 * </ul>
 * </p>
 */

public class Individual { 
    
    private Solution solution;
    private double comfort;
    private Event death;
    private Event reproduce;
    private Event mutate;

    /**
     * Creates an individual with the specified solution.
     *
     * @param s the solution of the individual
     */
    public Individual(Solution s){
        this.solution = s;
        this.comfort = this.solution.calculateComfort();    
    }

    /**
     * Creates a copy of the individual with the specified mode.
     * The mode determines the type of copy.
     * 
     * @param i the individual to copy
     * @param mode the mode of the copy
     */
    public Individual(Individual i, int mode) {
        // Assuming Solution have copy constructors
        if (mode == 0){
            this.solution = i.getSolution().reproSolution();
        }else{
            this.solution = i.getSolution().copySolution();
        }
        this.comfort = this.solution.calculateComfort();
    }

    /**
     * Mutates the individual's solution.
     * It calls the mutate() method of the solution and recalculates the comfort.
     */
    public void mutate(){
        this.solution = this.solution.mutate();
        this.comfort = this.solution.calculateComfort();
    }

    /**
     * Returns the solution of the individual.
     * 
     * @return the solution of the individual
     */
    public Solution getSolution(){
        return this.solution;
    }

    /** 
     * Sets the death event of the individual.
     * 
     * @param death the death event of the individual
     */
    public void setDeath(Event death){
        this.death = death;
    }

    /**
     * Sets the reproduction event of the individual.
     * 
     * @param reproduce the reproduction event of the individual
     */
    public void setReproduce(Event reproduce){
        this.reproduce = reproduce;
    }

    /**
     * Sets the mutation event of the individual.
     * 
     * @param mutate the mutation event of the individual
     */
    public void setMutate(Event mutate){
        this.mutate = mutate;
    }
    
    /**
     * Returns the death event of the individual.
     * 
     * @return the death event of the individual
     */
    public Event getDeath(){
        return this.death;
    }

    /**
     * Returns the reproduction event of the individual.
     * 
     * @return the reproduction event of the individual
     */
    public Event getReproduce(){
        return this.reproduce;
    }

    /**
     * Returns the mutation event of the individual.
     * 
     * @return the mutation event of the individual
     */
    public Event getMutate(){
        return this.mutate;
    }

    /**
     * Returns the comfort of the individual.
     * 
     * @return the comfort of the individual
     */
    public double getComfort(){
        return this.comfort;
    }

    /**
     * Returns the mean for the death rate of the individual.
     * 
     * @param mu special death rate parameter
     * @return the mean for the death rate of the individual
     */
    public double calculateDeath(int mu){
        double m;
        m = (1 - Math.log(1 - this.comfort))*mu;
        return m;
    }

    /**
     * Returns the mean for the reproduction rate of the individual.
     * 
     * @param ro special reproduction rate parameter
     * @return the mean for the reproduction rate of the individual
     */
    public double calculateReproduce(int ro){
        double m;
        m = (1 - Math.log(this.comfort))*ro;
        return m;
    }

    /**
     * Returns the mean for the mutation rate of the individual.
     * 
     * @param sigma special mutation rate parameter
     * @return the mean for the mutation rate of the individual
     */
    public double calculateMutate(int sigma){
        double m;
        m = (1 - Math.log(this.comfort))*sigma;
        return m;
    }
}
