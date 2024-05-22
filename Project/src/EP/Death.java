package EP;

public class Death extends Event{

    public Death(Population population, Individual individual, int parameter){
        super(population, individual, parameter);
        setTime();
    }


    public void setTime(){
        this.timestamp = this.individual.calculateDeath(this.parameter);
    }

    public void execute(){   //execute(population)?? 
        this.population.removeIndividual(this.individual);
        System.out.println("Death");
    }
    
}
