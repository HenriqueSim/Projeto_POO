package EP;

import DSS.Event;

public class Individual { 
    
    private Solution solution;    
    private double comfort;
    private Event death;
    private Event reproduce;
    private Event mutate;

    // Constructor
    public Individual(Solution s){
        this.solution = s;
        this.comfort = this.solution.calculateComfort();    
    }

    // Copy constructor
    public Individual(Individual i, int mode) {
        // Assuming Solution have copy constructors
        if (mode == 0){
            this.solution = i.getSolution().reproSolution();
        }else{
            this.solution = i.getSolution().copySolution();
        }
        this.comfort = this.solution.calculateComfort();
    }

    public void mutate(){
        this.solution = this.solution.mutate();
        this.comfort = this.solution.calculateComfort();
    }

    public Solution getSolution(){
        return this.solution;
    }

    public void setDeath(Event death){
        this.death = death;
    }

    public void setReproduce(Event reproduce){
        this.reproduce = reproduce;
    }

    public void setMutate(Event mutate){
        this.mutate = mutate;
    }
    
    public Event getDeath(){
        return this.death;
    }

    public Event getReproduce(){
        return this.reproduce;
    }

    public Event getMutate(){
        return this.mutate;
    }

    public double getComfort(){
        return this.comfort;
    }

    public double calculateDeath(int mu){
        double m;
        m = (1 - Math.log(1 - this.comfort))*mu;
        return m;
    }

    public double calculateReproduce(int ro){
        double m;
        m = (1 - Math.log(this.comfort))*ro;
        return m;
    }

    public double calculateMutate(int sigma){
        double m;
        m = (1 - Math.log(this.comfort))*sigma;
        return m;
    }
}
