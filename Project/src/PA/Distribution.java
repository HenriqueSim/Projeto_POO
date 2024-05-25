package PA;

import java.util.ArrayList;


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
        this.planetarySystems = planetarySystems;
        this.cost = Icost.getCost(id, planetarySystems);
    }
    


    public Distribution(int id){
        this.cost = 0;
        this.patrolID = 0;
        this.planetarySystems = new ArrayList<Integer>();
    }

    //public static List<Distribuition> dist;


    public int getCost(){
        return cost;
    }
    
}
