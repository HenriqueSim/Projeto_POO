package EP;

import DSS.*;
import DSS.Random_Exp;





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

        Population population = Population.getInstance();
        
        this.individual.mutate();

        //calculate new mutation
        Pec pec = Pec.getInstance();

        Random_Exp randomM = new Random_Exp(this.individual.calculateMutate(population.sigma));
        Reproduce mutate = new Reproduce(randomM.getRandom(), this.individual);
        if (mutate.getTimestamp() <= this.deathTimeStamp) {
            pec.addEvent(mutate);
            individual.setMutate(mutate);
        }

        
        System.out.println("Mutate");
    }
    
}
