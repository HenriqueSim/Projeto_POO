package Main;
import DSS.Pec;
import DSS.Probability_Distribution;
import DSS.Random_Exp;
import EP.*;
import PA.Empire;
import PA.MatrixC;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;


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
    	/* int numberInitialIndividuals = 7;
    	int epidemicThreshold = 40;
        int numberPatrols = 3;
        int numberPlanetarySystems = 5;
    	double maxSimTime = 120;
        int mu = 20;
        int ro = 1;
        int sigma = 1;
        */
        
        /* if (args.length != 8) {
            System.out.println("Usage: java -jar project.jar -r n m τ ν νmax µ ρ δ");
            System.exit(1);
        } */

        int numberPatrols = 0;
        int numberPlanetarySystems = 0;
        double maxSimTime = 0;
        int numberInitialIndividuals = 0;
        int epidemicThreshold = 0;
        int mu = 0;
        int ro = 0;
        int sigma = 0;

        if (args.length != 9 && args.length != 2) {
            System.out.println("First Fail!");
            System.out.println("Usage: java -jar project.jar -r n m τ ν νmax µ ρ δ OR java -jar project.jar -f <infile>");
            System.exit(1);
        }

        String option = args[0];
        System.out.println("Option: " + option);
        if(option.equals("-r")){
            System.out.println("Running with random values");
            numberPatrols = Integer.parseInt(args[1]);
            numberPlanetarySystems = Integer.parseInt(args[2]);
            maxSimTime = Double.parseDouble(args[3]);
            numberInitialIndividuals = Integer.parseInt(args[4]);
            epidemicThreshold = Integer.parseInt(args[5]);
            mu = Integer.parseInt(args[6]);
            ro = Integer.parseInt(args[7]);
            sigma = Integer.parseInt(args[8]);
            MatrixC matrixC = MatrixC.getInstance(numberPatrols, numberPlanetarySystems);
        }else if (option.equals("-f")) {
            if (args.length != 2) {
                System.out.println("Usage: java -jar project.jar -f <infile>");
                System.exit(1);
            }
            String file = args[1];
            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                String line = br.readLine();
                if (line == null) {
                    throw new IOException("File is empty or only contains header line");
                }

                String[] params = line.trim().split("\\s+");
                numberPatrols = Integer.parseInt(params[0]);
                numberPlanetarySystems = Integer.parseInt(params[1]);
                maxSimTime = Double.parseDouble(params[2]);
                numberInitialIndividuals = Integer.parseInt(params[3]);
                epidemicThreshold = Integer.parseInt(params[4]);
                mu = Integer.parseInt(params[5]);
                ro = Integer.parseInt(params[6]);
                sigma = Integer.parseInt(params[7]);
                MatrixC matrixC = MatrixC.getInstance(file);
            } catch (IOException e) {
                e.printStackTrace();
                System.exit(1);
            }
        } else {
            System.out.println("Invalid option. Usage: java -jar project.jar -r n m τ ν νmax µ ρ δ OR java -jar project.jar -f <infile>");
            System.exit(1);
        }

        System.out.println("Number of Patrols: " + numberPatrols);
        System.out.println("Number of Planetary Systems: " + numberPlanetarySystems);
        System.out.println("Max Simulation Time: " + maxSimTime);
        System.out.println("Number of Initial Individuals: " + numberInitialIndividuals);
        System.out.println("Epidemic Threshold: " + epidemicThreshold);
        System.out.println("Mu: " + mu);
        System.out.println("Ro: " + ro);
        System.out.println("Sigma: " + sigma);

        double currentTime = 0;
        double nextEventTime = 0;

        double nextOutputTime = currentTime + maxSimTime/20;
        
        int observationNumber = 1;


        Epidemic epidemic;

        MatrixC matrixC = MatrixC.getInstance(); 
        matrixC.printMatrix();

        //Initialize PEC
        Pec pec = Pec.getInstance();
        pec.setMaxSimTime(maxSimTime);

    	Population population = Population.getInstance();
        population.setConstants(epidemicThreshold, numberPlanetarySystems, numberPatrols, mu, ro, sigma);
        
        //Create initial individuals and add them to the population
        Individual ind;
        for (int i = 0; i < numberInitialIndividuals; i++){
            population.addIndividual(ind = new Individual(new Empire(numberPatrols, numberPlanetarySystems)));
            // calculate new events
            Probability_Distribution randomD = new Random_Exp(ind.calculateDeath(population.mu));
            Death death = new Death(randomD.getRandom(), ind);
            pec.addEvent(death);
            ind.setDeath(death); // ------------------------------

            Random_Exp randomR = new Random_Exp(ind.calculateReproduce(population.ro));
            Reproduce reproduce = new Reproduce(randomR.getRandom(), ind, death.getTimestamp());
            if (reproduce.compareTo(death) <= 0) {
                pec.addEvent(reproduce);
                ind.setReproduce(reproduce); // ------------------------------
            }

            Random_Exp randomM = new Random_Exp(ind.calculateMutate(population.sigma));
            Mutate mutate = new Mutate(randomM.getRandom(), ind, death.getTimestamp());
            if (mutate.compareTo(death) <= 0) {
                pec.addEvent(mutate);
                ind.setMutate(mutate); // ------------------------------
            }

        }
        
        //printOutput(currentTime);

        //Simulation loop
        //runsim();
        while ((pec.hasPendingEvents()) && population.getBestIndividual().getComfort()!=1){
            if (nextEventTime > nextOutputTime){
                System.out.println("Observation " + observationNumber + ":"); //("Observation " + observationNumber + ":")
                observationNumber++;
                printOutput(nextOutputTime);
                nextOutputTime += (maxSimTime/20);
                System.out.println(nextOutputTime);

            }   
            //System.out.println("Number of Inds:" + population.getN_ind());
            if (population.getN_ind() > epidemicThreshold){
                //System.out.println("EPIDEMIC----------------------------------------");
                epidemic = new Epidemic();
                //printOutput(currentTime);
                //System.out.println("Number of Inds after Epidemic:" + population.getN_ind());
            }else{
                IEvent nextEvent = pec.nextEvent();

                //currentTime = ((Event) nextEvent).getTimestamp();
                
                //Execute event
                nextEvent.execute();
                //System.out.println(nextEvent + " " + nextEvent.getIndividual());
                if(pec.hasPendingEvents()){
                    nextEventTime = ((Event)pec.peekEvent()).getTimestamp();
                }
            }
        }
        while(observationNumber<=20){
            // System.out.println(currentTime);
            System.out.println("Observation " + observationNumber + ":");
            observationNumber++;
            printOutput(nextOutputTime);
            nextOutputTime += (maxSimTime/20);
        }

        //System.out.println("Simulation Finished at: " + currentTime);


    }

    public static void printOutput(double currentTime){
        Population population = Population.getInstance();
        Pec pec = Pec.getInstance();

        
        System.out.println("    Present instant:                  " + currentTime);
        System.out.println("    Number of realized events:        " + pec.getNumberExecutedEvents());
        System.out.println("    Population size:                  " + population.getN_ind());
        System.out.println("    Number of epidemics:              " + Epidemic.getNumberEpidemics());
        System.out.println("    Best distribution of the patrols: " + (((Empire)population.getBestIndividual().getSolution()).getFormatedEmpire()));
        System.out.println("    Empire policing time:             " + (((Empire)population.getBestIndividual().getSolution()).getPolicingTime()));
        System.out.println("    Comfort:                          " + population.getBestIndividual().getComfort());
        
        //population.sortIndividuals();
        
        ArrayList<Individual> bestFive = population.getBestFive();

        /* // Automatically survive top 5 unique individuals
        int count = 0;
        for (int i = 0; i < population.getN_ind() && count < 5; i++) {
            Individual individual = population.getIndividualByIndex(i);
            
            if (!uniqueIndividuals.contains(individual.getSolution().getFormatedEmpire()) && 
            !individual.getSolution().getFormatedEmpire().equals(population.getBestIndividual().getSolution().getFormatedEmpire())) {
                
                uniqueIndividuals.add(individual.getSolution().getFormatedEmpire());
                bestFive.add(individual);
                count++;
            }
        } */

        int index = 0, aux = 0; 
        if(bestFive.size() == 0){
            System.out.println("    Other candidates distributions:   ");

        }
        else if ((((Empire)population.getBestIndividual().getSolution()).getFormatedEmpire()).equals((((Empire)bestFive.get(0).getSolution())).getFormatedEmpire()) && !bestFive.isEmpty()){
            index = 1;
            aux = 1;     
        }

        for(; index < Math.min(bestFive.size(), population.getN_ind()); index++){
            if(index==aux){
            System.out.println("    Other candidates distributions:   " + (bestFive.get(index).getSolution().getFormatedEmpire()) +" : " 
            + (((Empire)bestFive.get(index).getSolution()).getPolicingTime()) +" : "
            +   bestFive.get(index).getComfort());
            }else{  
            System.out.println("                                      " + bestFive.get(index).getSolution().getFormatedEmpire() +" : " 
            + (((Empire)bestFive.get(index).getSolution()).getPolicingTime()) +" : "
            +   bestFive.get(index).getComfort());
            }  
        }

        /* int index =0, aux = 0; 
        if(population.getN_ind() == 0){
        System.out.println("    Other candidates distributions:   ");
        }
        else if (population.getBestIndividual()==population.getIndividualByIndex(0)){
            index =1;
            aux = 1;     
        }
        for(; index < Math.min(5+aux, population.getN_ind()); index++){
            if(index==aux){
        System.out.println("    Other candidates distributions:   " + (((Empire)population.getIndividualByIndex(index).getSolution()).getFormatedEmpire()) +" : " 
        + (((Empire)population.getIndividualByIndex(index).getSolution()).getPolicingTime()) +" : "
        +   population.getIndividualByIndex(index).getComfort());
        }else{  
        System.out.println("                                      " + (((Empire)population.getIndividualByIndex(index).getSolution()).getFormatedEmpire()) +" : " 
        + (((Empire)population.getIndividualByIndex(index).getSolution()).getPolicingTime()) +" : "
        +   population.getIndividualByIndex(index).getComfort());
        }  

        } */
        
    }

}


