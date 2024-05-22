package PA;

import DSS.Event;

public class Reproduce extends Event {

    public Reproduce(Population population, Individual individual, int parameter){
        super(population, individual, parameter);
        setTime();
    }


    public void setTime(){
        this.timestamp = this.individual.calculateReproduction(this.parameter);
    }

    public void execute(){

        List<Distribuition> distribuitions = this.population.getDistribuitions();
        
        int n = this.population.getN();
        int m = this.population.getM();
        //calculate how many systems to change
        //int changes = 

        Individual newIndividual = this.individual.reproduce(this.population.m); //???
        this.population.addIndividual(newIndividual);

        this.population.reproduce(this.individual);

        System.out.println("Reproduce");

        //Create a new individual based on the parents
        

    }
    
}
