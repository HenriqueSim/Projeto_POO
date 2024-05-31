package PA;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

/*********************************************
 * Distribution.java
 * 
 * This class represents a distribution of patrols in the empire
 * Constructors:
 *  - Distribution(int id, ArrayList<Integer> planetarySystems): creates a distribution with the specified id and planetary systems
 *  - Distribution(int id): creates a random distribution that assings to the specified id
 * Attributes:
 * - cost: the cost of the distribution
 * - patrolID: the id of the patrol
 * - planetarySystems: the planetary systems assigned to the patrol
 * - Icost: the cost matrix
 * 
 *********************************************/
public class Distribution {

    public int cost;
    public int patrolID;
    public ArrayList<Integer> planetarySystems;
    public Cost Icost = MatrixC.getInstance();

    public Distribution(int id, ArrayList<Integer> planetarySystems){
        this.patrolID = id;
        this.planetarySystems = new ArrayList<>(planetarySystems);
        this.cost = Icost.calculateCost(id, planetarySystems);
    }
    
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

    public void recalculateCost(){
        this.cost = Icost.calculateCost(patrolID, planetarySystems);
    }
    public int getCost(){
        return cost;
    }

    public int getPatrolID(){
        return patrolID;
    }

    public ArrayList<Integer> getPlanetarySystems(){
        return planetarySystems;
    }

    public void setPlanetarySystems(ArrayList<Integer> planetarySystems){
        this.planetarySystems = planetarySystems;
    }

    public void setCost(int cost){
        this.cost = cost;
    }

    public void setPatrolID(int patrolID){
        this.patrolID = patrolID;
    }

}