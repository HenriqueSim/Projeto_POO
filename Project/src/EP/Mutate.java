package EP;

import java.util.List;
import java.util.Random;

public class Mutate extends Event{

    public Mutate(Population population, Individual individual, int parameter){
        super(population, individual, parameter);
        setTime();
    }
        
    public void setTime(){
        this.timestamp = this.individual.calculateMutation(this.parameter);
    }

    public void execute(){

        //List<Distribuition> distribuitions = this.population.getDistribuitions();
        List<Distribuition> newDistribuitions = new ArrayList<>(this.individual.getDistribuitions());
        int m = this.population.getM(); //getM() por criar
        int n = this.population.getN(); //getN() por criar
        //generate r = random 1--m
        Random random = new Random();
        int p = random.nextInt(m);
        int j = -1;
        //see which distriuition has r and remove from distribuition
        outerloop:
        for(Distribuition d : newDistribuitions){
            j++;
            for(int i : d.planetarySystems){
                if(d.planetarySystems.get(i) == p){
                    d.planetarySystems.remove(i);
                    break outerloop;
                }
            }
        }
        // add to new distribuition --> newDistribuition
        int r = random.nextInt(n-1);
        if(r >= j){
            r++;
        }
        newDistribuitions.get(r).planetarySystems.add(p);

        // this.individual.distirbuition = newDistribuition
        this.individual.setDistribuitions(newDistribuitions);
        // new mutate
        this.individual.setTz();
        this.individual.calculateFitness(this.population.getTmin());
        
        
        //this.population.mutate(this.individual);???
        
        System.out.println("Mutate");
    }
    
}
