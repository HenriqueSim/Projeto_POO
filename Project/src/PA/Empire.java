package PA;

import EP.Solution;
import java.util.ArrayList;
import java.util.Random;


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
        return t_min/tz;
    }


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
    }

    public double getComfort(){
        return this.comfort;
    }


    
}
