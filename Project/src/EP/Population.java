package EP;

import java.util.ArrayList;
import java.util.Random;

import DSS.Pec;
import DSS.Random_Exp;
import PA.*;

/*********************************************
 * Class Population
 * 
 * This class represents the population of the Evolution Programming algorithm
 * 
 * 
 * 
 * 
 *********************************************/

public class Population {

    private ArrayList<Individual> individuals;
    private int m;
    private int n;
    public int mu;
    public int ro;
    public int sigma;
    private int n_ind;


    private static Population instance;

    // Step 2: Make the constructor private to prevent instantiation from other classes
    private Population() {
    }

    // Step 3: Provide a public static method to get the instance
    public static Population getInstance() {
        if (instance == null) {
            instance = new Population();
        }
        return instance;
    }

    public void setConstants(int nMaxIndividuals, int m, int n, int mu, int ro, int sigma){
        this.individuals = new ArrayList<Individual>(nMaxIndividuals);
        this.m = m;
        this.n = n;
        this.mu = mu;
        this.ro = ro;
        this.sigma = sigma;
    }

    public int getN(){
            return this.n;
    }

    public int getM(){
        return this.m;
    }

    public int getMu(){
        return this.mu;
    }

    public int getRo(){
        return this.ro;
    }

    public int getSigma(){
        return this.sigma;
    }

    public int getN_ind(){
        return this.n_ind;
    }

    public void setIndividuals(ArrayList<Individual> individuals) {
        this.individuals = individuals;
    }
    
    public ArrayList<Individual> getIndividuals() {
        return this.individuals;
    }

    public void addIndividual(Individual ind){
        this.individuals.add(ind);
        this.n_ind++;
    }

    public void removeIndividual(Individual ind){
        this.individuals.remove(ind);
        this.n_ind--;
    }
}
