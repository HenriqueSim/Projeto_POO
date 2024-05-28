package EP;

import DSS.*;
import java.util.List;
import java.util.Random;

import DSS.Random_Exp;
import PA.Distribution;

import java.util.Iterator;




public class Mutate extends Event{

    private Individual individual;
    private double deathTimeStamp;


    public Mutate(double timestamp, Individual individual, double deathTimeStamp){
        super(timestamp);
        this.deathTimeStamp = deathTimeStamp;
        setIndividual(individual);
    }
        
    void setIndividual(Individual individual) {
        this.individual = individual;
    }

    Individual getIndividual() {
        return this.individual;
    }

    public void execute(){

        List<Distribution> distribuitions = getIndividual().getDistributions();
        Population population = Population.getInstance();

        int m = population.getM(); //getM() por criar
        int n = population.getN(); //getN() por criar
        
        //generate r = random 1--m
        Random random = new Random();
        int p = random.nextInt(m);
        int j = -1;

        //see which distriuition has r and remove from distribuition
        outerloop:
        for(Distribution d : distribuitions){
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
        getIndividual().getSolution().calculateComfort();

        //calculate new mutation
        Pec pec = Pec.getInstance();

        Random_Exp randomM = new Random_Exp(getIndividual().calculateMutate(population.sigma));
        Reproduce mutate = new Reproduce(randomM.getRandom(), getIndividual());
        if (mutate.getTimestamp() <= this.deathTimeStamp) {
            pec.addEvent(mutate);
            individual.setMutate(mutate);
        }

        
        System.out.println("Mutate");
    }
    
}
