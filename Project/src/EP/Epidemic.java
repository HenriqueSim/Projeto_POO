package EP;

import DSS.Pec;

import java.util.ArrayList;
import java.util.Random;

/**
 * Class that represents an epidemic operator.
 * It is responsible for removing individuals from the population once it reaches a certain threshold.
 * 
 * The class has one method, executeEpidemic(), which removes individuals from the population based on a probability of survival,
 * and another method, getNumberEpidemics(), which returns the number of epidemics that have occurred.
 * 
 */
public class Epidemic {
    
    private static int numberEpidemics = 0;

    /**
     * Constructor for the Epidemic class.
     * It calls the executeEpidemic() method and increments the number of epidemics.
     */
    public Epidemic() {
        executeEpidemic();
        numberEpidemics++;
    }

    /**
     * Method that removes individuals from the population based on a probability of survival.
     * It guarentees that the best five different individuals are not removed (it can include the {@link EP.Population#getBestIndividual bestIndividual} if it's alive).
     * The probability of survival is determined by 2/3 of the comfort of the individual.
     * Individuals with a higher comfort have a higher probability of survival.
     * The method also removes the events associated with the individuals that have died.
     */
    public void executeEpidemic() {

        Population population = Population.getInstance();

        ArrayList<Individual> individuals = population.getIndividuals();
        
        // List to hold survivors
        ArrayList<Individual> survivors = population.getBestFive();
        ArrayList<Individual> dead = new ArrayList<>();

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

    /**
     * Method that returns the number of epidemics that have occurred.
     * 
     * @return the number of epidemics that have occurred
     */
    public static int getNumberEpidemics(){
        return numberEpidemics;
    }
}



