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
    private int mu;
    private int ro;
    private int sigma;
    private int n_ind;

    private static Population instance;

    // Step 2: Make the constructor private to prevent instantiation from other classes
    private Population( int nMaxIndividuals) {

        this.individuals = new ArrayList<Individual>(nMaxIndividuals);
        //createPopulation(v);
    }

    // Step 3: Provide a public static method to get the instance
    public static Population getInstance(int nMaxIndividuals) {
        if (instance == null) {
            instance = new Population(nMaxIndividuals);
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

    public int getM(){
        return this.m;
    }

    public int getN_ind(){
        return this.n_ind;
    }

    public void setIndividuals(ArrayList<Empire> individuals) {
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

    // public void createPopulation(int v){
    //     Pec pec = Pec.getInstance();

    //     for (int i = 0; i < v; i++){
    //         addIndividual(new Individual(new Empire));

    //         Random_Exp randomD = new Random_Exp(this.individuals.get(i).calculateDeath(this.mu));
    //         Death death = new Death(randomD.getRandom(), this.individuals.get(i));
    //         pec.addEvent(death);

    //         Random_Exp randomR = new Random_Exp(this.individuals.get(i).calculateReproduce(this.ro));
    //         Reproduce reproduce = new Reproduce(randomR.getRandom(), this.individuals.get(i));
    //         if(reproduce.compareTo(death) <= 0){
	// 	        pec.addEvent(reproduce);
    //         }

    //         Random_Exp randomM = new Random_Exp(this.individuals.get(i).calculateMutate(this.sigma));
    //         Mutate mutate = new Mutate(randomM.getRandom(), this.individuals.get(i));
    //         if(mutate.compareTo(death) <= 0){
    //             pec.addEvent(mutate);
    //         }
    //     }
    // }
}
