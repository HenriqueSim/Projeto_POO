package EP;

public class Evolution implements Notification_handler{
    
    private Population population;

    public Evolution(Population pop){
        this.population = pop;
    }


    public void notify(){
        System.out.println("Evolution has been notified");
    }


}
