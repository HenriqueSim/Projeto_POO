package PA;

import EP.Solution;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.Set;


/*********************************************
 * Class Empire
 * 
 * This class represents an empire which is a possible solution to the problem
 * This is also the individual of the population (Evolution Programming package)
 * 
 * 
 * 
 * 
 *********************************************/
public class Empire implements Solution{

    private double comfort;
    private ArrayList<Distribution> distributions;
    private MatrixC matrix;   //Pointer to the matrix?
    private int nPatrols;
    private int nPlanetarySystems;
    private double tz;

    public Empire(ArrayList<Distribution> distributions, int nPatrols){
        this.matrix = MatrixC.getInstance();
        this.distributions = distributions;
        this.comfort = calculateComfort();
    }

    public Empire(int nPatrols, int nPlanetarySystems){
        this.matrix = MatrixC.getInstance();
        this.nPlanetarySystems = nPlanetarySystems;
        this.distributions = new ArrayList<>();
        this.nPatrols = nPatrols;
        initializeDistributionsRandom();
        this.comfort = calculateComfort();
    }

    //Copy constructor
    private Empire(Empire e, int mode){
        this.matrix = e.matrix;
        this.nPlanetarySystems = e.getNPlanetarySystems();
        this.nPatrols = e.getNPatrols();
        this.distributions = copyDistributions(e.getDistributions());
        this.comfort = e.getComfort();
        if (mode == 0){
            reproduceEmpire();
        }
        this.comfort = calculateComfort();
    }

    public Solution reproSolution() {
        // Create and return a deep copy of the current Empire instance
        return new Empire(this,0); // Assuming a copy constructor exists in Empire
    }

    public Solution copySolution() {
        return new Empire(this, 1);
    }

    public ArrayList<Distribution> copyDistributions(ArrayList<Distribution> e_distributions){
        ArrayList<Distribution> distributionsCopy = new ArrayList<>(e_distributions.size());
        int i = 0;
        for (Distribution dist:e_distributions){
            distributionsCopy.add(new Distribution(i, dist.getPlanetarySystems()));
            i++;
        }
        return distributionsCopy;
    }

    public void reproduceEmpire(){
        int m = this.nPlanetarySystems;
        int n = this.nPatrols;
        // List<Distribuitin> newDistribuitins = new
        // ArrayList<>(getIndividual().getDistribuitins());
        int numToRemove = (int) Math.floor((1 - this.comfort) * m);
        Random random = new Random();

        List<Integer> removedSystems = new ArrayList<>();
        List<Integer> removedFromPatrols = new ArrayList<>();
        
        Set<Integer> usedNumbers = new HashSet<>();

        for (int i = 0; i < numToRemove; i++) {
                // Generate random system to remove
                int p;
                do {
                    p = random.nextInt(m);
                } while (usedNumbers.contains(p));
                
                usedNumbers.add(p);
                int k = -1;
                innerloop: for (Distribution d : this.distributions) {
                    k++;
                    Iterator<Integer> iterator = d.planetarySystems.iterator();
                    while (iterator.hasNext()) {
                        int j = iterator.next();
                        if (j == p) {
                            // Save the removed system and its original patrol
                            removedSystems.add(j);
                            removedFromPatrols.add(k);
                            // Remove the system from the list
                            iterator.remove();
                            break innerloop;
                        }
                    }
                }
        }

        for (int removedSystem : removedSystems) {
            int originalPatrol = removedFromPatrols.get(removedSystems.indexOf(removedSystem));
            int r = originalPatrol;
            while (r == originalPatrol){
                r = random.nextInt(n);
            } 
            this.distributions.get(r).planetarySystems.add(removedSystem);
        }

        for(Distribution d : this.distributions){
            d.recalculateCost();
        }
    }

    public Solution mutate(){

        int m = this.nPlanetarySystems;
        int n = this.nPatrols;
        //generate r = random 1--m
        Random random = new Random();
        int p = random.nextInt(m);
        int j = -1;

        //see which distriuition has r and remove from distribuition
        outerloop:
        for(Distribution d : this.distributions){
            j++;
            Iterator<Integer> iterator = d.planetarySystems.iterator();
            while (iterator.hasNext()) {
                int i = iterator.next();
                if (i == p) {
                    iterator.remove();  // Correct way to remove while iterating
                    break outerloop;
                }
            }
        }
        // add to new distribuition --> newDistribuition
        int r = random.nextInt(n);
        while(r == j){
            r = random.nextInt(n);
        }

        this.distributions.get(r).planetarySystems.add(p);
        
        for(Distribution d : this.distributions){
            d.recalculateCost();
        }
        
        this.comfort = calculateComfort();
        return this;
    }

    public double calculateComfort(){
        double tz = 0;
        double t_min = this.matrix.getT_min();
        double t_aux = 0;

        //Calculate the cost of the most time consuming patrol
        for (int i = 0; i < this.nPatrols; i++){
            if (tz < (t_aux = this.distributions.get(i).getCost())) {
                tz = t_aux;
            }
        }

        //Calculate the comfort of the empire
        this.tz = tz;
        return t_min/tz;
    }

    private void initializeDistributionsRandom(){
        int nElements;      //Number of planetary systems for the specific distribution
        int sumPlanetarySystems = 0;    //Sum of the planetary systems for the distributions assigned to the moment
        ArrayList<Integer> usedSystems = new ArrayList<>();
        
        int systemId;
        int j=0;
        Random rand = new Random();
        for (int i = 0; i < this.nPatrols; i++){
            ArrayList<Integer> Systems = new ArrayList<>() ;
            if (i == this.nPatrols - 1){
                nElements = this.nPlanetarySystems - sumPlanetarySystems;
            }
            else{sumPlanetarySystems += nElements = rand.nextInt(this.nPlanetarySystems - sumPlanetarySystems);}
            while (j < nElements){
                systemId=rand.nextInt(this.nPlanetarySystems);
                if(usedSystems.contains(systemId) == false){
                    usedSystems.add(systemId);
                    Systems.add(systemId);
                    j++;
                }
            }
            j=0;
            this.distributions.add(new Distribution(i,Systems));
            //Systems.clear();
            
        }
        /*        for (Distribution d : this.distributions) {
            System.out.println("patrol " + d.patrolID + d.planetarySystems);
        } */

    }
    //
    /* 
    private void initializeDistributionsRandom(){
        int nElements;      //Number of planetary systems for the specific distribution
        int sumPlanetarySystems = 0;    //Sum of the planetary systems for the distributions assigned to the moment
        Random rand = new Random();
        for (int i = 0; i < this.nPatrols; i++){
            if (i == this.nPatrols - 1){
                nElements = this.nPlanetarySystems - sumPlanetarySystems;
            }
            else{
                sumPlanetarySystems += nElements = rand.nextInt(this.nPlanetarySystems - sumPlanetarySystems);
            }
            this.distributions.add(new Distribution(i, nElements, nPlanetarySystems));
        }
    }*/

    public double getComfort(){
        return this.comfort;
    }

    public ArrayList<Distribution> getDistributions(){
        return this.distributions;
    }

    public String getFormatedEmpire(){
        int i=0;
        StringBuilder formatedEmpireDist = new StringBuilder();
        formatedEmpireDist.append("{");

        for (Distribution dist:distributions) {
            ArrayList<Integer> sublist = dist.getPlanetarySystems();
            Collections.sort(sublist);
            formatedEmpireDist.append("{");

            for (int j = 0; j < sublist.size(); j++) {
                formatedEmpireDist.append(sublist.get(j));
                if (j < sublist.size() - 1) {
                    formatedEmpireDist.append(",");
                }
            }

            formatedEmpireDist.append("}");
            if (i < distributions.size() - 1) {
                formatedEmpireDist.append(",");
            }
            i++;
        }

        formatedEmpireDist.append("}");
        return formatedEmpireDist.toString();
    }

    // Override equals to compare the formatted empire strings
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        String that = (String) obj;
        if(this.getFormatedEmpire().equals(that)){
            System.out.println("equals");
        }
        return this.getFormatedEmpire().equals(that);
    }

    // Override hashCode to use the formatted empire string
    @Override
    public int hashCode() {
        return this.getFormatedEmpire().hashCode();
    }


    public double getPolicingTime(){
        return tz;
    }

    public int getNPlanetarySystems(){
        return this.nPlanetarySystems;
    }

    public int getNPatrols(){
        return this.nPatrols;
    }


    
}
