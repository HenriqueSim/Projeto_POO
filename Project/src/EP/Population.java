package EP;

import java.util.ArrayList;

public class Population {

    private ArrayList<Individual> individuals;
    private int m;
    private int n;
    private int n_ind = 0;

    private static Population instance;

    // Step 2: Make the constructor private to prevent instantiation from other classes
    private Population(int n_ind, int n) {
        this.n = n;
        this.individuals = new ArrayList<Individual>();
    }

    // Step 3: Provide a public static method to get the instance
    public static Population getInstance(int n_ind, int m, int n) {
        if (instance == null) {
            instance = new Population( n_ind, n);
        }
        return instance;
    }

    public void setN(int n){
        this.n = n;
    }

    public int getN(){
            return this.n;
    }

    public void setM(int m){
        this.m = m;
    }

    public void setN_ind(int n_ind){
        this.n_ind = n_ind;
    }

    public int getM(){
        return this.m;
    }

    public int getN_ind(){
        return this.n_ind;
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
