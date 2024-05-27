package Main;
import DSS.Pec;
import EP.*;
import PA.MatrixC;
import PA.Empire;


/**********************************************************************
 *  Class Main_loop
 * 
 * Implements the main loop of the simulation that will run until there are no more events to process.
 * pseudo code:
 *  while (Pec has pending events) {
 *     event = Pec.nextEvent();
 *     event.process();
 *  }
 **********************************************************************/
public class Main_loop{

    public static void main(String[] args) {
        
    	//Parameters (they should be arguments of the program but im defining them here for now)
    	int numberInitialIndividuals = 5;
    	int epidemicThreshold = 8;
        int numberPatrols = 3;
        int numberPlanetarySystems = 5;
    	double maxSimTime = 500;
        double currentTime = 0;
        int mu = 1;
        int ro = 1;
        int sigma = 1;


        MatrixC matrixC = MatrixC.getInstance(3, 5);

    	Population population = Population.getInstance();
        //population.setConstants(epidemicThreshold, numberPlanetarySystems, numberPatrols, mu, ro, sigma);
        
        //Create initial individuals and add them to the population
        for (int i = 0; i < numberInitialIndividuals; i++){
            population.addIndividual(new Individual(new Empire(numberPatrols, numberPlanetarySystems)));
        }
        //For cycle - add initial individuals
        for (int i = 0; i< numberInitialIndividuals; i++){
            for (int j = 0; j< numberPatrols; j++){
                //initialDistributions.add(new Distribution(j,planetarySystems,)); ///???
                //TODO
            }
        }
        //Initialize PEC
        Pec pec = Pec.getInstance();

        //Add initial events
            //Calculate Reproduce, Death and Mutate for each of the initial individuals (empires)
            for (int i = 0; i < numberInitialIndividuals; i++){
                //Reproduce
                //Death
                //Mutate
                    //check which events to add
                        //add all events before death:
                        //if death time > reproduce time:
                            //add reproduce
                        //if death time > mutation time:
                            //add mutation
                        //add death
            }

        //Simulation loop
        while (currentTime < maxSimTime && pec.hasPendingEvents()){
            if (population.getN_ind() == epidemicThreshold){
                //EPIDEMIC TODO
            }
            IEvent nextEvent = pec.nextEvent();
            currentTime = ((Event) nextEvent).getTimestamp();
            //Execute event
            nextEvent.execute();
        }

        System.out.println("Simulation Finished at: " + currentTime);


    }

}
