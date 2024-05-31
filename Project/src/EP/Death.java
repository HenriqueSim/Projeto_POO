package EP;

import DSS.Event;

public class Death extends Event{

    private Individual individual;

    public Death(double timestamp, Individual individual){
        super(timestamp);
        this.individual = individual;
    }

    public void execute(){
        Population population = Population.getInstance();
        population.removeIndividual(this.individual);
    }
    
}
