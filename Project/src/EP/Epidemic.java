package EP;

import DSS.Pec;

import java.util.ArrayList;
import java.util.Random;

public class Epidemic {
    private static int numberEpidemics = 0;

    public Epidemic() {
        executeEpidemic();
        numberEpidemics++;
    }

    public void executeEpidemic() {

        Population population = Population.getInstance();

        ArrayList<Individual> individuals = population.getIndividuals();
        
        // List to hold survivors
        ArrayList<Individual> survivors = population.getBestFive();
        ArrayList<Individual> dead = new ArrayList<>();

        /* // Automatically survive top 5
        for (int i = 0; i < Math.min(5, individuals.size()); i++) {
            survivors.add(individuals.get(i));
        }

         */

        Random random = new Random();
        // For the rest, determine survival by probability
        for (int i = 0; i < individuals.size(); i++) {
            Individual individual = individuals.get(i);
            
            if(survivors.contains(individual)){
                continue;
            }

            double probabilityOfSurvival = 2.0 / 3.0 * individual.getComfort();

            if (random.nextDouble() < probabilityOfSurvival) {
                survivors.add(individual);
            }
            else {
                dead.add(individual);
            }
        }

        Pec pec = Pec.getInstance();

         for(Individual individual : dead){
            pec.removeEvent(individual.getDeath());
            pec.removeEvent(individual.getReproduce());
            pec.removeEvent(individual.getMutate());
        } 


        // Update population with survivors
        population.setIndividuals(survivors);

        
    }

    public static int getNumberEpidemics(){
        return numberEpidemics;
    }
}



