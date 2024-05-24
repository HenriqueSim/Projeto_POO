package EP;

import java.util.List;
import java.util.Random;

public class Mutate extends Event{

    private Empire empire;

    public Mutate(int timestamp, Empire empire){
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

        //List<Distribuition> distribuitions = this.population.getDistribuitions();
        List<Distribuition> newDistribuitions = new ArrayList<>(getEmpire().getDistribuitions());
        List<Distribuition> distribuitions = getEmpire().getDistribuitions();

        Population population = Population.getInstance();

        int m = population.getM(); //getM() por criar
        int n = population.getN(); //getN() por criar
        
        //generate r = random 1--m
        Random random = new Random();
        int p = random.nextInt(m);
        int j = -1;

        //see which distriuition has r and remove from distribuition
        outerloop:
        for(Distribuition d : distribuitions){
            j++;
            Iterator<Integer> iterator = d.planetarySystems.iterator();
            while (iterator.hasNext()) {
                int i = iterator.next();
                if (i == p) {
                    iterator.remove();  // Correct way to remove while iterating
                    break outerloop;
                }
            }
        }
        // add to new distribuition --> newDistribuition
        int r = random.nextInt(n-1);
        if(r >= j){
            r++;
        }
        distribuitions.get(r).planetarySystems.add(p);

        // new comfort
        getEmpire().calculateComfort();

        //calculate new mutation
        
        System.out.println("Mutate");
    }
    
}
