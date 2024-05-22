package EP;

public class Death extends Event{

    //individuo = new Individuo();

    public Death(int time){
        super(time);
    }

    public void execute(){
        System.out.println("Death");
        //notify(this.individuo, death);
    }
}
