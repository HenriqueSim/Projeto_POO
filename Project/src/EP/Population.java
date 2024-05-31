package EP;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;


/**
 * The {@code Population} class represents the population of individuals.
 * It provides constructors to create a population with a specified number of individuals
 * and methods to get and set the attributes of the population.
 * <p>
 * Constructors:
 * <ul>
 *     <li>{@link #Population(int)}: creates a population with the specified number of individuals</li>
 * </ul>
 * </p>
 * <p>
 * Attributes:
 * <ul>
 *     <li>{@code individuals}: the list of individuals in the population</li>
 *     <li>{@code n_ind}: the number of individuals in the population</li>
 *     <li>{@code bestIndividual}: the best fitted individual in the population</li>
 * </ul>
 * </p>
 */
public class Population {

    private ArrayList<Individual> individuals;
    private int m;
    private int n;
    public int mu;
    public int ro;
    public int sigma;
    private int n_ind;
    private Individual bestIndividual; // store best fitted Individual
    private static Population instance;


    private Population() {
    }

    /**
     * Creates a population with the specified number of individuals.
     *
     * @param nMaxIndividuals the number of individuals in the population
     */
    public static Population getInstance() {
        if (instance == null) {
            instance = new Population();
        }
        return instance;
    }

    /**
     * Add an individual to the population.
     * Side effect: updates the best individual in the population, if necessary.
     * @param ind
     */
    public void addIndividual(Individual ind){
        this.individuals.add(ind);
        this.n_ind++;
        //Store the best fitted individual
        if(this.bestIndividual == null){
            setBestIndividual(ind);
        }
        else if(this.bestIndividual.getComfort() < ind.getComfort()){
            setBestIndividual(ind); 
        }
    }

    /**
     * Remove an individual from the population.
     * @param ind
     */
    public void removeIndividual(Individual ind){
        this.individuals.remove(ind);
        this.n_ind--;
    }

    /**
     * Update the best individual in the population.
     * @param ind
     */
    public void updatedIndividual(Individual ind){
        if(this.bestIndividual.getComfort() < ind.getComfort()){
            setBestIndividual(ind);
        }      
    }

    /**
     * Recalculate the best individual in the population.
     * Side effect: updates the best individual in the population, if necessary.
     * Especially used in mutation.
     */
    public void recalculateBestIndividual(){
        for(Individual ind:this.individuals){
            if(this.bestIndividual.getComfort() < ind.getComfort()){
                setBestIndividual(ind);
            }  
        }
    }

    /**
     * Set the constants of the population.
     * @param nMaxIndividuals
     * @param m
     * @param n
     * @param mu
     * @param ro
     * @param sigma
     */
    public void setConstants(int nMaxIndividuals, int m, int n, int mu, int ro, int sigma){
        this.individuals = new ArrayList<Individual>(nMaxIndividuals);
        this.m = m;
        this.n = n;
        this.mu = mu;
        this.ro = ro;
        this.sigma = sigma;
    }

    /**
     * Get the n constant of the population.
     * @return
     */
    public int getN(){
            return this.n;
    }

    /**
     * Get the m constant of the population.
     * @return
     */
    public int getM(){
        return this.m;
    }

    /**
     * Get the number of individuals of the population.
     * @return
     */
    public int getN_ind(){
        return this.n_ind;
    }

    /**
     * Set the individuals of the population.
     * @param individuals
     */
    public void setIndividuals(ArrayList<Individual> individuals) {
        this.individuals = individuals;
        this.n_ind = individuals.size();
    }
    
    /**
     * Get the individuals of the population.
     * @return
     */
    public ArrayList<Individual> getIndividuals() {
        return this.individuals;
    }

    /**
     * Get the best individual of the population.
     * @return
     */
    public Individual getBestIndividual(){
        return this.bestIndividual;
    }

    /**
     * Set the best individual of the population.
     * @param ind
     */
    public void setBestIndividual(Individual ind){
        this.bestIndividual= new Individual(ind,1);
    }

    /**
     * Set the best individual of the population.
     * @param ind
     */
    public void SetRandomBestIndividual(){
        Random r = new Random();
        int i = r.nextInt(n_ind);
        while(individuals.get(i)==bestIndividual){
            i = r.nextInt(n_ind);
        }
        setBestIndividual(individuals.get(i));
    }

    /**
     * Sort the individuals of the population by comfort in a descending order.
     * 
     */
    public void sortIndividuals(){
        Collections.sort(individuals, Comparator.comparing(Individual::getComfort).reversed());
    }
    
    /**
     * Get the individual of the population by index.
     * @param index
     * @return
     */
    public Individual getIndividualByIndex(int index){
        return individuals.get(index);
    }

    /**
     * Get the best five unique individuals of the population.
     * @return
     */
    public ArrayList<Individual> getBestFive(){

        ArrayList<Individual> bestFive = new ArrayList<>();
        if(getIndividuals().isEmpty()){
            return bestFive;
        }

        sortIndividuals();
        // Set to track unique distributions
        Set<String> uniqueIndividuals = new HashSet<>();
        // Automatically survive top 5 unique individuals
        int count = 0;
        int i = 0;
        if (individuals.get(0).getComfort()==1){
            i++;
        }
        for (; i < individuals.size() && count < 5; i++) {
            Individual individual = individuals.get(i);
            if (!uniqueIndividuals.contains(individual.getSolution().getFormatedEmpire())) {
                uniqueIndividuals.add(individual.getSolution().getFormatedEmpire());
                bestFive.add(individual);
                count++;
            }
        }
        return bestFive;
    }
}
