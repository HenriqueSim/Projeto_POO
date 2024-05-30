package EP;

import DSS.*;





public class Mutate extends Event{

    private Individual individual;
    private double deathTimeStamp;


    public Mutate(double timestamp, Individual individual, double deathTimeStamp){
        super(timestamp);
        this.deathTimeStamp = deathTimeStamp;
        setIndividual(individual);
    }

    public Mutate(double timestamp, Individual individual) {
        super(timestamp);
        setIndividual(individual);
        //System.out.println("Reproduce" + " " + individual + " " + timestamp);
    }

        
    void setIndividual(Individual individual) {
        this.individual = individual;
    }

    Individual getIndividual() {
        return this.individual;
    }

    public void execute(){
        int flag = 0;

        Population population = Population.getInstance();
        if(this.individual == population.getBestIndividual()){
            population.SetRandomBestIndividual();
            flag = 1;
        }

        this.individual.mutate();

        //calculate new mutation
        Pec pec = Pec.getInstance();

        Random_Exp randomM = new Random_Exp(this.individual.calculateMutate(population.sigma));
        Mutate mutate = new Mutate(getTimestamp() + randomM.getRandom(), this.individual);
        if (mutate.getTimestamp() <= this.deathTimeStamp) {
            pec.addEvent(mutate);
            individual.setMutate(mutate);
        }
        //Notify population an individual has been changed
        if (flag == 1){
            population.recalculateBestIndividual();
        }else{
            population.updatedIndividual(this.individual);
        }
        //System.out.println("Mutate "+this.individual);
    }
    
}
