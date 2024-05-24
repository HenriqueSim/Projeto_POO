package PA;

import java.util.ArrayList;
public class Distribution {

    public int cost;
    public int patrolID;
    public ArrayList<Integer> planetarySystems;
    public Cost Icost;

    public Distribution(int id, ArrayList<Integer> planetarySystems, Cost Icost){
        
        //implement the getCost method from the Cost interface
        this.patrolID = id;
        this.planetarySystems = planetarySystems;
        this.cost = Icost.getCost(id, planetarySystems);
    }

    //public static List<Distribuition> dist;


    public int getCost(){
        return cost;
    }
    
}
