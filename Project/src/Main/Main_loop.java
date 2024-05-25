package Main;
import DSS.Pec;
import EP.*;
import PA.MatrixC;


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
    	int initialIndividuals = 5;
    	int epidemicThreshold = 8;
        int numberPatrols = 3;
        int numberPlanetarySystems = 5;
    	double maxSimTime = 500;
        double currentTime = 0;

        MatrixC matrixC = MatrixC.getInstance(3, 5);

    	Population population = Population.getInstance(initialIndividuals, numberPatrols, numberPlanetarySystems);
        //For cycle - add initial individuals

        //Initialize PEC
        Pec pec = Pec.getInstance();

        //Add initial events

        //Simulation loop
        while (currentTime < maxSimTime && pec.hasPendingEvents()){
            IEvent nextEvent = pec.nextEvent();
            currentTime = ((Event) nextEvent).getTimestamp();
            //Execute event
            nextEvent.execute();
        }

        System.out.println("Simulation Finished at: " + currentTime);


    }

}
