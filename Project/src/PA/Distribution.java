package PA;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

/**
 * The {@code Distribution} class represents a distribution of patrols in the empire.
 * It provides constructors to create a distribution with specified or random planetary systems
 * and methods to get and set the attributes of the distribution.
 * <p>
 * Constructors:
 * <ul>
 *     <li>{@link #Distribution(int, ArrayList)}: creates a distribution with the specified id and planetary systems</li>
 *     <li>{@link #Distribution(int, int, int)}: creates a random distribution that assigns to the specified id</li>
 * </ul>
 * </p>
 * <p>
 * Attributes:
 * <ul>
 *     <li>{@code cost}: the cost of the distribution</li>
 *     <li>{@code patrolID}: the id of the patrol</li>
 *     <li>{@code planetarySystems}: the planetary systems assigned to the patrol</li>
 *     <li>{@code Icost}: the cost matrix</li>
 * </ul>
 * </p>
 */
public class Distribution {

    /** The cost of the distribution */
    public int cost;
    
    /** The id of the patrol */
    public int patrolID;
    
    /** The planetary systems assigned to the patrol */
    public ArrayList<Integer> planetarySystems;
    
    /** The cost matrix */
    public Cost Icost = MatrixC.getInstance();

    /**
     * Creates a distribution with the specified id and planetary systems.
     *
     * @param id the id of the patrol
     * @param planetarySystems the list of planetary systems assigned to the patrol
     */
    public Distribution(int id, ArrayList<Integer> planetarySystems){
        this.patrolID = id;
        this.planetarySystems = new ArrayList<>(planetarySystems);
        this.cost = Icost.calculateCost(id, planetarySystems);
    }
    
    /**
     * Creates a random distribution that assigns the specified id.
     * The random distribution assigns a unique set of planetary systems.
     *
     * @param id the id of the patrol
     * @param nPlanetarySystems the number of planetary systems to assign
     * @param totalPlanetarySystems the total number of planetary systems available
     */
    public Distribution(int id, int nPlanetarySystems, int totalPlanetarySystems){
        this.patrolID = id;
        this.planetarySystems = new ArrayList<>();
        Set<Integer> uniqueNumbers = new HashSet<>();
        Random random = new Random();

        while (uniqueNumbers.size() < nPlanetarySystems) {
            uniqueNumbers.add(random.nextInt(totalPlanetarySystems));
        }

        this.planetarySystems.addAll(uniqueNumbers);
        this.cost = Icost.calculateCost(id, planetarySystems);
    }

    /**
     * Recalculates the cost of the distribution based on the current patrol ID and planetary systems.
     */
    public void recalculateCost(){
        this.cost = Icost.calculateCost(patrolID, planetarySystems);
    }

    /**
     * Returns the cost of the distribution.
     *
     * @return the cost of the distribution
     */
    public int getCost(){
        return cost;
    }

    /**
     * Returns the id of the patrol.
     *
     * @return the id of the patrol
     */
    public int getPatrolID(){
        return patrolID;
    }

    /**
     * Returns the list of planetary systems assigned to the patrol.
     *
     * @return the list of planetary systems
     */
    public ArrayList<Integer> getPlanetarySystems(){
        return planetarySystems;
    }

    /**
     * Sets the planetary systems assigned to the patrol.
     *
     * @param planetarySystems the new list of planetary systems
     */
    public void setPlanetarySystems(ArrayList<Integer> planetarySystems){
        this.planetarySystems = planetarySystems;
    }

    /**
     * Sets the cost of the distribution.
     *
     * @param cost the new cost of the distribution
     */
    public void setCost(int cost){
        this.cost = cost;
    }

    /**
     * Sets the id of the patrol.
     *
     * @param patrolID the new id of the patrol
     */
    public void setPatrolID(int patrolID){
        this.patrolID = patrolID;
    }

}
