package PA;

import DSS.Event;

public abstract class Mutate extends Event{

    public Mutate(int time){
        super(time);
    }
        
    public void execute(){
        System.out.println("Mutate");
    }
    
}
