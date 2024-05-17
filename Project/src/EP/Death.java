package EP;

public class Death extends Event{

    public Death(int time){
        super(time);
    }

    public void execute(){
        System.out.println("Death");
    }
    
}
