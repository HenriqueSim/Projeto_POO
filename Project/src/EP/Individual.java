package EP;

import java.util.ArrayList;
import java.util.List;
import PA.*;

public class Individual { 
    
    private Solution solution;    
    private double comfort;
    private ArrayList<Distribution> distributions;
    private int tz = 0; // Cost of the most m consuming patrol

    public Individual(Solution s){
        
        //setDistribuitions();
        this.solution = s;
        //setTz();
        
        //getComfort(t_min);
    }


    public void setDistribuitions(List<Distribution> distributions){
        this.distributions = new ArrayList<>(distributions);
    }
    
    
    public ArrayList<Distribution> getDistribuitions(){
        return this.distributions;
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

    public double calculateReproduction(int ro){
        double m = 0;
        m = (1 - Math.log(this.comfort))*ro;
        return m;
    }

    public double calculateMutation(int sigma){
        double m = 0;
        m = (1 - Math.log(this.comfort))*sigma;
        return m;
    }

}
