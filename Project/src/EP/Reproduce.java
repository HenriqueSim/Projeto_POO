package EP;

import PA.*;

public class Reproduce extends Event {

    private Empire empire;
    private deathTimeStamp;

    public Reproduce(int timestamp, Empire empire){
        super(timestamp);
        setEmpire(empire);
    }

    void setEmpire(Empire empire) {
        this.empire = empire;
    }

    Empire getEmpire() {
        return this.empire;
    }

    public void execute(){

        Population population = Population.getInstance();

        int m = population.getM();
        int n = population.getN();
        

        List<Distribuition> newDistribuitions = new ArrayList<>();
        for (Distribuition d : getEmpire().getDistribuitions()) {
            newDistribuitions.add(new Distribuition(d)); // Create deep copies <-----
        }

        /* To create deep copy of Distribuition
        public Distribuition(Distribuition other) {
            this.planetarySystems = new ArrayList<>(other.planetarySystems);
        }
        */

        //List<Distribuition> newDistribuitions = new ArrayList<>(getEmpire().getDistribuitions());
        int numToRemove = (int) Math.floor((1 - getEmpire().getComfort())*m);
        Random random = new Random();

        List<Integer> removedSystems = new ArrayList<>();
        List<Integer> removedFromPatrols = new ArrayList<>();

        for (int i = 0; i < numToRemove; i++) {
            // Generate random system to remove
            int p = random.nextInt(m);
            int k = -1;
            outerloop:
            for(Distribuition d : newDistribuitions){
                k++;
                Iterator<Integer> iterator = d.planetarySystems.iterator();
                while(iterator.hasNext()){
                    int j = iterator.next();
                    if(j == p){
                        // Save the removed system and its original patrol
                        removedSystems.add(j);
                        removedFromPatrols.add(k);
                        // Remove the system from the list
                        iterator.remove();
                        break outerloop;
                    }
                }            
            }
        }

        for (int removedSystem : removedSystems) {
            // Ensure we don't place it back in its original patrol
            int r = random.nextInt(n-1);
            if(r >= removedFromPatrols.get(removedSystems.indexOf(removedSystem))){
                r++;
            }
            getEmpire().distribuitions.get(r).planetarySystems.add(removedSystem);
            //bind.distribuitions.get(r).planetarySystems.add(removedSystem); 
        }
                        
        Empire newEmpire = new Empire(newDistribuitions);
        population.addEmpire(newEmpire);

        //calculate new reproduce - parent (verify if it is post to death)
        //calculate new events 

        System.out.println("Reproduce");

    }
    

    // verify if it is post to death
}


