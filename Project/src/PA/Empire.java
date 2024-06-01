package PA;

import EP.Solution;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.Set;


/**
 * The {@code Empire} class represents an empire in a patrol allocation simulation.
 * It implements the {@code Solution} interface, allowing it to be used within an evolutionary programming context.
 * The class maintains a list of patrol distributions and calculates the comfort level of the empire based on patrol costs.
 * <p>
 * Constructors:
 * <ul>
 *     <li>{@link #Empire(int, int)}: creates an empire with the specified number of patrols and planetary systems</li>
 *     <li>{@link #Empire(Empire, int)}: copy constructor to create a new empire from an existing one, with an option to reproduce</li>
 * </ul>
 * </p>
 * <p>
 * Methods:
 * <ul>
 *     <li>{@link #reproSolution()}: reproduces the empire to create a new solution</li>
 *     <li>{@link #copySolution()}: creates a copy of the current empire</li>
 *     <li>{@link #reproduceEmpire()}: reproduces the empire by removing a percentage of the planetary systems and adding them to a different patrol</li>
 *     <li>{@link #mutate()}: mutates the empire by removing a planetary system from a random patrol and adding it to a different patrol</li>
 *     <li>{@link #calculateComfort()}: calculates the comfort level of the empire</li>
 *     <li>{@link #initializeDistributionsRandom()}: initializes the distributions of the empire with random planetary systems</li>
 *     <li>{@link #getComfort()}: returns the comfort level of the empire</li>
 *     <li>{@link #getDistributions()}: returns the list of distributions in the empire</li>
 *     <li>{@link #getFormatedSolution()}: returns a formatted string representation of the empire</li>
 *     <li>{@link #getPolicingTime()}: returns the total policing time of the empire</li>
 *     <li>{@link #getNPlanetarySystems()}: returns the number of planetary systems in the empire</li>
 *     <li>{@link #getNPatrols()}: returns the number of patrols in the empire</li>
 * </ul>
 * </p>
 */
public class Empire implements Solution{

    /** The comfort level of the empire */
    private double comfort;
    
    /** The list of distributions in the empire */
    private ArrayList<Distribution> distributions;
    
    /** The matrix used for cost calculations */
    private MatrixC matrix;
    
    /** The number of patrols in the empire */
    private int nPatrols;
    
    /** The number of planetary systems in the empire */
    private int nPlanetarySystems;
    
    /** The total policing time of the empire */
    private double tz;

    /**
     * Creates an empire with the specified number of patrols and planetary systems.
     *
     * @param nPatrols the number of patrols
     * @param nPlanetarySystems the number of planetary systems
     */
    public Empire(int nPatrols, int nPlanetarySystems){
        this.matrix = MatrixC.getInstance();
        this.nPlanetarySystems = nPlanetarySystems;
        this.distributions = new ArrayList<>();
        this.nPatrols = nPatrols;
        initializeDistributionsRandom();
        this.comfort = calculateComfort();
    }

    /**
     * Copy constructor to create a new empire from an existing one, with an option to reproduce.
     *
     * @param e the existing empire to copy
     * @param mode the mode of reproduction (0 to reproduce, 1 to copy)
     */
    private Empire(Empire e, int mode){
        this.matrix = e.matrix;
        this.nPlanetarySystems = e.getNPlanetarySystems();
        this.nPatrols = e.getNPatrols();
        this.distributions = copyDistributions(e.getDistributions());
        this.comfort = e.getComfort();
        if (mode == 0){
            reproduceEmpire();
        }
        this.comfort = calculateComfort();
    }

    /**
     * Reproduces the empire to create a new solution.
     *
     * @return the new reproduced solution
     */
    public Solution reproSolution() {
        return new Empire(this,0);
    }

    /**
     * Creates a copy of the current empire.
     *
     * @return the copied solution
     */
    public Solution copySolution() {
        return new Empire(this, 1);
    }

    /**
     * Copies the distributions from the given list of distributions.
     *
     * @param e_distributions the list of distributions to copy
     * @return the copied list of distributions
     */
    public ArrayList<Distribution> copyDistributions(ArrayList<Distribution> e_distributions){
        ArrayList<Distribution> distributionsCopy = new ArrayList<>(e_distributions.size());
        int i = 0;
        for (Distribution dist:e_distributions){
            distributionsCopy.add(new Distribution(i, dist.getPlanetarySystems()));
            i++;
        }
        return distributionsCopy;
    }

    /**
     * Reproduces the empire by removing a percentage of the planetary systems and adding them to a different patrol.
     */
    public void reproduceEmpire(){
        int m = this.nPlanetarySystems;
        int n = this.nPatrols;
        int numToRemove = (int) Math.floor((1 - this.comfort) * m);
        Random random = new Random();
        List<Integer> removedSystems = new ArrayList<>();
        List<Integer> removedFromPatrols = new ArrayList<>();
        Set<Integer> usedNumbers = new HashSet<>();

        for (int i = 0; i < numToRemove; i++) {
                // Generate random system to remove
                int p;
                do {
                    p = random.nextInt(m);
                } while (usedNumbers.contains(p));
                
                usedNumbers.add(p);
                int k = -1;
                innerloop: for (Distribution d : this.distributions) {
                    k++;
                    Iterator<Integer> iterator = d.getPlanetarySystems().iterator();
                    while (iterator.hasNext()) {
                        int j = iterator.next();
                        if (j == p) {
                            // Save the removed system and its original patrol
                            removedSystems.add(j);
                            removedFromPatrols.add(k);
                            // Remove the system from the list
                            iterator.remove();
                            break innerloop;
                        }
                    }
                }
        }

        for (int removedSystem : removedSystems) {
            int originalPatrol = removedFromPatrols.get(removedSystems.indexOf(removedSystem));
            int r = originalPatrol;
            while (r == originalPatrol){
                r = random.nextInt(n);
            } 
            this.distributions.get(r).getPlanetarySystems().add(removedSystem);
        }

        for(Distribution d : this.distributions){
            d.recalculateCost();
        }
    }

    /**
     * Mutates the empire by removing a planetary system from a random patrol and adding it to a different patrol.
     *
     * @return the mutated solution
     */
    public Solution mutate(){
        int m = this.nPlanetarySystems;
        int n = this.nPatrols;
        //generate r = random 1--m
        Random random = new Random();
        int p = random.nextInt(m);
        int j = -1;

        //see which distriuition has r and remove from distribuition
        outerloop:
        for(Distribution d : this.distributions){
            j++;
            Iterator<Integer> iterator = d.getPlanetarySystems().iterator();
            while (iterator.hasNext()) {
                int i = iterator.next();
                if (i == p) {
                    iterator.remove();
                    break outerloop;
                }
            }
        }
        // add to new distribuition --> newDistribuition
        int r = random.nextInt(n);
        while(r == j){
            r = random.nextInt(n);
        }

        this.distributions.get(r).getPlanetarySystems().add(p);
        
        for(Distribution d : this.distributions){
            d.recalculateCost();
        }
        
        this.comfort = calculateComfort();
        return this;
    }

    /**
     * Calculates the comfort level of the empire.
     *
     * @return the comfort level of the empire
     */
    public double calculateComfort(){
        double tz = 0;
        double t_min = this.matrix.getT_min();
        double t_aux = 0;

        //Calculate the cost of the most time consuming patrol
        for (int i = 0; i < this.nPatrols; i++){
            if (tz < (t_aux = this.distributions.get(i).getCost())) {
                tz = t_aux;
            }
        }

        //Calculate policing time of the empire
        this.tz = tz;
        //Return the comfort of the empire
        return t_min/tz;
    }

    /**
     * Initializes the distributions of the empire with random planetary systems.
     */
    private void initializeDistributionsRandom(){
        int nElements;      //Number of planetary systems for the specific distribution
        int sumPlanetarySystems = 0;    //Sum of the planetary systems for the distributions assigned to the moment
        ArrayList<Integer> usedSystems = new ArrayList<>();
        int systemId;
        int j=0;
        Random rand = new Random();

        for (int i = 0; i < this.nPatrols; i++){
            ArrayList<Integer> Systems = new ArrayList<>() ;
            if (i == this.nPatrols - 1){
                nElements = this.nPlanetarySystems - sumPlanetarySystems;
            }
            else{sumPlanetarySystems += nElements = rand.nextInt(this.nPlanetarySystems - sumPlanetarySystems);}
            while (j < nElements){
                systemId=rand.nextInt(this.nPlanetarySystems);
                if(usedSystems.contains(systemId) == false){
                    usedSystems.add(systemId);
                    Systems.add(systemId);
                    j++;
                }
            }
            j=0;
            this.distributions.add(new Distribution(i,Systems));
        }
    }

    /**
     * Returns the comfort level of the empire.
     *
     * @return the comfort level of the empire
     */
    public double getComfort(){
        return this.comfort;
    }

    /**
     * Returns the list of distributions in the empire.
     *
     * @return the list of distributions in the empire
     */
    public ArrayList<Distribution> getDistributions(){
        return this.distributions;
    }

    /**
     * Returns a formatted string representation of the empire.
     *
     * @return the formatted string representation of the empire
     */
    public String getFormatedSolution(){
        int i=0;
        StringBuilder formatedEmpireDist = new StringBuilder();
        formatedEmpireDist.append("{");

        for (Distribution dist:distributions) {
            ArrayList<Integer> sublist = dist.getPlanetarySystems();
            Collections.sort(sublist);
            formatedEmpireDist.append("{");

            for (int j = 0; j < sublist.size(); j++) {
                formatedEmpireDist.append(sublist.get(j));
                if (j < sublist.size() - 1) {
                    formatedEmpireDist.append(",");
                }
            }

            formatedEmpireDist.append("}");
            if (i < distributions.size() - 1) {
                formatedEmpireDist.append(",");
            }
            i++;
        }

        formatedEmpireDist.append("}");
        return formatedEmpireDist.toString();
    }

    /**
     * Compares this empire with another object for equality.
     *
     * @param obj the object to compare with
     * @return {@code true} if the objects are equal, {@code false} otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        String that = (String) obj;
        if(this.getFormatedSolution().equals(that)){
            System.out.println("equals");
        }
        return this.getFormatedSolution().equals(that);
    }

    /**
     * Returns the hash code of this empire.
     *
     * @return the hash code of this empire
     */
    @Override
    public int hashCode() {
        return this.getFormatedSolution().hashCode();
    }

    /**
     * Returns the total policing time of the empire.
     *
     * @return the total policing time of the empire
     */
    public double getPolicingTime(){
        return tz;
    }

    /**
     * Returns the number of planetary systems in the empire.
     *
     * @return the number of planetary systems
     */
    public int getNPlanetarySystems(){
        return this.nPlanetarySystems;
    }

    /**
     * Returns the number of patrols in the empire.
     *
     * @return the number of patrols
     */
    public int getNPatrols(){
        return this.nPatrols;
    }
}
