package EP;

import DSS.Pec;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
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
        
        // Sort individuals by comfort level in descending order
        Collections.sort(individuals, Comparator.comparing(Individual::getComfort).reversed());

        // List to hold survivors
        ArrayList<Individual> survivors = new ArrayList<>();
        ArrayList<Individual> dead = new ArrayList<>();

        // Automatically survive top 5
        for (int i = 0; i < Math.min(5, individuals.size()); i++) {
            survivors.add(individuals.get(i));
        }

        Random random = new Random();

        // For the rest, determine survival by probability
        for (int i = 5; i < individuals.size(); i++) {
            Individual individual = individuals.get(i);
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



