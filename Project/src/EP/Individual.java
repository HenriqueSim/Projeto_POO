package EP;

public abstract class Individual { 
    
    //private Matrix matrix;  
    private double comfort;
    private ArrayList<Distribuition> distribuitions;
    private int tz = 0; // Cost of the most m consuming patrol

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
        double m = 0;
        m = (1 - log(1 - this.fitness))*mu;
        return m;
    }

    public double calculateReproduction(int ro){
        double m = 0;
        m = (1 - log(this.fitness))*ro;
        return m;
    }

    public double calculateMutation(int sigma){
        double m = 0;
        m = (1 - log(this.fitness))*sigma;
        return m;
    }

}
