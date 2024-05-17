package PA;

public class Empire implements Solution{

    private int fitness;
    private MatrixC matrix;
    private Distribution[] distributions;
    private int nPatrols;

    public Empire(MatrixC matrix){
        this.fitness = 0;
        this.matrix = matrix;
    }

    public int calculateFitness(){

        int tz = 0;
        int t_min = this.matrix.getT_min();

        //Calculate the cost of the most time consuming patrol
        for (int i = 0; i < this.nPatrols; i++){
            if (tz < this.distributions[i].getCost()) {
                tz = this.distributions[i].getCost();
            }
        }

        //Calculate the fitness of the empire
        return this.fitness = t_min/tz;
    }
    
}
