package EP;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;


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
    private Individual bestIndividual; // store best fitted Individual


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

    public void addIndividual(Individual ind){
        this.individuals.add(ind);
        this.n_ind++;
        //Store the best fitted individual
        if(this.bestIndividual == null){
            setBestIndividual(ind);
        }
        else if(this.bestIndividual.getComfort() < ind.getComfort()){
            setBestIndividual(ind); 
        }
    }

    public void removeIndividual(Individual ind){
        this.individuals.remove(ind);
        this.n_ind--;
    }

    public void updatedIndividual(Individual ind){
        if(this.bestIndividual.getComfort() < ind.getComfort()){
            setBestIndividual(ind);
        }      
    }

    public void recalculateBestIndividual(){
        for(Individual ind:this.individuals){
            if(this.bestIndividual.getComfort() < ind.getComfort()){
                setBestIndividual(ind);
            }  
        }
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

    public int getN_ind(){
        return this.n_ind;
    }

    public void setIndividuals(ArrayList<Individual> individuals) {
        this.individuals = individuals;
        this.n_ind = individuals.size();
    }
    
    public ArrayList<Individual> getIndividuals() {
        return this.individuals;
    }

    public Individual getBestIndividual(){
        return this.bestIndividual;
    }

    public void setBestIndividual(Individual ind){
        this.bestIndividual= new Individual(ind,1);
    }

    public void SetRandomBestIndividual(){
        Random r = new Random();
        int i = r.nextInt(n_ind);
        while(individuals.get(i)==bestIndividual){
            i = r.nextInt(n_ind);
        }
        setBestIndividual(individuals.get(i));
    }

    public void sortIndividuals(){
        Collections.sort(individuals, Comparator.comparing(Individual::getComfort).reversed());
    }
    
    public Individual getIndividualByIndex(int index){
        return individuals.get(index);
    }

    public ArrayList<Individual> getBestFive(){

        ArrayList<Individual> bestFive = new ArrayList<>();
        if(getIndividuals().isEmpty()){
            return bestFive;
        }

        sortIndividuals();
        // Set to track unique distributions
        Set<String> uniqueIndividuals = new HashSet<>();
        // Automatically survive top 5 unique individuals
        int count = 0;
        int i = 0;
        if (individuals.get(0).getComfort()==1){
            i++;
        }
        for (; i < individuals.size() && count < 5; i++) {
            Individual individual = individuals.get(i);
            if (!uniqueIndividuals.contains(individual.getSolution().getFormatedEmpire())) {
                uniqueIndividuals.add(individual.getSolution().getFormatedEmpire());
                bestFive.add(individual);
                count++;
            }
        }
        return bestFive;
    }


}
