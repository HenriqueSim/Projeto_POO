package PA;

import java.util.ArrayList;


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

    public Empire(ArrayList<Distribution> distributions, int nPatrols){
        this.matrix = MatrixC.getInstance();
        this.distributions = distributions;
        this.comfort = calculateComfort();
    }

    public Empire(int nPatrols){
        this.matrix = MatrixC.getInstance();
        this.distributions = new ArrayList<Distribution>();
        initializeDistributionsRandom();
        this.comfort = 0;
        this.nPatrols = nPatrols;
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
        for (int i = 0; i < this.nPatrols; i++){
            this.distributions.add(new Distribution(i));
        }
    }

    public int getComfort(){
        return this.comfort;
    }


    
}
