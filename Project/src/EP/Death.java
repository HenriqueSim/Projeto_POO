package EP;

public class Death extends Event{

    private Empire empire;

    public Death(int timestamp, Empire empire){
        super(timestamp);
        setEmpire(empire);
    }

    public void execute(){
        Population population = Population.getInstance();
        population.removeEmpire(this.empire);
        System.out.println("Death");
    }
    
}
