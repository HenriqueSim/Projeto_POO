package EP;

import PA.*;
import java.util.ArrayList;

public class Individual { 
    
    private Solution solution;    
    private double comfort;
    private ArrayList<Distribution> distributions;
    private int tz = 0; // Cost of the most m consuming patrol
    private Event death;
    private Event reproduce;
    private Event mutate;

    public Individual(Solution s){
        this.solution = s;
        this.comfort = this.solution.calculateComfort();    
    }

    public Solution getSolution(){
        return this.solution;
    }
    public void setDistributions(ArrayList<Distribution> distributions){
        this.distributions = distributions;
    }
    
    public ArrayList<Distribution> getDistributions(){
        return this.distributions;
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

    public void setTz(){

        for (int i = 0; i < this.distributions.size(); i++){
            if (this.tz < this.distributions.get(i).getCost()){
                this.tz = this.distributions.get(i).getCost();
            }  
        }    
    }

    public double getComfort(){
        return this.comfort;
    }


    public double calculateDeath(int mu){
        double m = 0;
        m = (1 - Math.log(1 - this.comfort))*mu;
        return m;
    }

    public double calculateReproduce(int ro){
        double m = 0;
        m = (1 - Math.log(this.comfort))*ro;
        return m;
    }

    public double calculateMutate(int sigma){
        double m = 0;
        m = (1 - Math.log(this.comfort))*sigma;
        return m;
    }

}
