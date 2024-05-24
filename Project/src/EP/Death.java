package EP;

public class Death extends Event{

    private Empire empire;

    public Death( int timestamp, Empire empire){
        super(timestamp);
        setEmpire(empire);
    }

    void setEmpire(Empire empire) {
        this.Empire = empire;
    }

    Empire getEmpire() {
        return this.empire;
    }

    public void execute(){
        Population population = Population.getInstance();
        population.removeEmpire(getEmpire());
        System.out.println("Death");
    }
    
}
