package EP;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Random;

public class Epidemic {


    public Epidemics() {
        executeEpidemic();
    }

    public void executeEpidemic() {
        Population population = Population.getInstance();

        ArrayList<Empire> individuals = population.getIndividuals();
        
        // Sort individuals by comfort level in descending order
        Collections.sort(individuals, Comparator.comparing(Empire::getComfort).reversed());

        // List to hold survivors
        ArrayList<Empire> survivors = new ArrayList<>();

        // Automatically survive top 5
        for (int i = 0; i < Math.min(5, individuals.size()); i++) {
            survivors.add(individuals.get(i));
        }

        Random random = new Random();

        // For the rest, determine survival by probability
        for (int i = 5; i < individuals.size(); i++) {
            Empire individual = individuals.get(i);
            double probabilityOfSurvival = 2.0 / 3.0 * individual.getComfort();

            if (random.nextDouble() < probabilityOfSurvival) {
                survivors.add(individual);
            }
        }

        // Update population with survivors
        population.setIndividuals(survivors);
    }
}

