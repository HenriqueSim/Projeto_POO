package PA;

public class Distribution {

    public int cost;
    public int patrolID;
    public int[] planetarySystems;
    public Cost Icost;

    public Distribution(int id, int[] planetarySystems,  Cost Icost){
        
        //implement the getCost method from the Cost interface
        this.patrolID = id;
        this.planetarySystems = planetarySystems;
        this.cost = Icost.getCost(id, planetarySystems);
    }


    public int getCost(){
        return cost;
    }
    
}
