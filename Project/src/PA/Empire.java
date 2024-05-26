package PA;

import java.util.ArrayList;
import java.util.Random;

import EP.Solution;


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

    private int comfort;
    private ArrayList<Distribution> distributions;
    private MatrixC matrix;   //Pointer to the matrix?
    private int nPatrols;
    private int nPlanetarySystems;

    public Empire(ArrayList<Distribution> distributions, int nPatrols){
        this.matrix = MatrixC.getInstance();
        this.distributions = distributions;
        this.comfort = calculateComfort();
    }

    public Empire(int nPatrols, int nPlanetarySystems){
        this.matrix = MatrixC.getInstance();
        this.nPlanetarySystems = nPlanetarySystems;
        this.distributions = new ArrayList<Distribution>();
        this.nPatrols = nPatrols;
        initializeDistributionsRandom();
        this.comfort = calculateComfort();
    }



    public int calculateComfort(){

        int tz = 0;
        int t_min = this.matrix.getT_min();
        int t_aux = 0;

        //Calculate the cost of the most time consuming patrol
        for (int i = 0; i < this.nPatrols; i++){
            if (tz < (t_aux = this.distributions.get(i).getCost())) {
                tz = t_aux;
            }
        }

        //Calculate the comfort of the empire
        return this.comfort = t_min/tz;
    }


    public void initializeDistributionsRandom(){
        int nElements = 0;      //Number of planetary systems for the specific distribution
        int sumPlanetarySystems = 0;    //Sum of the planetary systems for the distributions assigned to the moment
        Random rand = new Random();
        for (int i = 0; i < this.nPatrols; i++){
            if (i == this.nPatrols - 1){
                nElements = this.nPlanetarySystems - sumPlanetarySystems;
            }
            else{
                sumPlanetarySystems += nElements = rand.nextInt(this.nPlanetarySystems - sumPlanetarySystems);
            }
            this.distributions.add(new Distribution(i, nElements));
        }
    }

    public int getComfort(){
        return this.comfort;
    }


    
}
