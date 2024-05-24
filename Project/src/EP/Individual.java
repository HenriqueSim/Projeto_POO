package EP;

public abstract class Individual { 
    
    //private Matrix matrix;  
    private double fitness;
    private ArrayList<Distribuition> distribuitions;
    //private int n; // Number of patrols
    //private int m; // Number of planetary systems
    private int tz = 0; // Cost of the most time consuming patrol

    public Individual(double t_min, List<Distribuition> distribuitions){
        
        setDistribuitions();
        
        setTz();
        
        calculateFitness(t_min);
    }


    public void setDistribuitions(List<Distribuition> distribuitions){
        this.distribuitions = new ArrayList<>(distribuitions);
    }
    
    
    public ArrayList<Distribuition> getDistribuitions(){
        return this.distribuitions;
    }

    public void setTz(){

        for (int i = 0; i < this.distribuitions.size(); i++){
            if (this.tz < this.distribuitions.get(i).getCost()){
                this.tz = this.distribuitions.get(i).getCost();
            }  
        }    
    }

    public void calculateFitness(double t_min){
        this.fitness = t_min/this.tz;      
    }

    public double getFitness(){
        return this.fitness;
    }


    public double calculateDeath(int mu){
        double time = 0;
        time = (1 - log(1 - this.fitness))*mu;
        return time;
    }

    public double calculateReproduction(int ro){
        double time = 0;
        time = (1 - log(this.fitness))*ro;
        return time;
    }

    public double calculateMutation(int sigma){
        double time = 0;
        time = (1 - log(this.fitness))*sigma;
        return time;
    }

    /*  
    public Individual reproduce(Individual ind){
        // Create a new individual
        return new Individual();

    }
    public createEvents(int nu, int ro){
        // Create events
        double time = 0;
        time = (1 - log(1 - this.fitness))*nu;
    
        Event death = new Death(time);
    
    }
    */

}
