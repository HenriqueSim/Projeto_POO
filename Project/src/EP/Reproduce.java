package EP;

import DSS.*;


public class Reproduce extends Event {

    private Individual individual;
    private double deathTimeStamp;

    public Reproduce(double timestamp, Individual individual, double deathTimeStamp) {
        super(timestamp);
        this.deathTimeStamp = deathTimeStamp;
        setIndividual(individual);
    }

    public Reproduce(double timestamp, Individual individual) {
        super(timestamp);
        setIndividual(individual);
    }

    void setIndividual(Individual individual) {
        this.individual = individual;
    }

    Individual getIndividual() {
        return this.individual;
    }

    public void execute() {
 
        Population population = Population.getInstance();

        Individual newIndividual = new Individual(this.individual,0);

        population.addIndividual(newIndividual);

        Pec pec = Pec.getInstance();

        // calculate new reproduce - parent (verify if it is post to death)
        Random_Exp randomR0 = new Random_Exp(getIndividual().calculateReproduce(population.ro));
        Reproduce reproduce0 = new Reproduce(getTimestamp() + randomR0.getRandom(), getIndividual());
        if (reproduce0.getTimestamp() <= this.deathTimeStamp) {
            pec.addEvent(reproduce0);
            individual.setReproduce(reproduce0);
        }

        // calculate new events
        Random_Exp randomD = new Random_Exp(newIndividual.calculateDeath(population.mu));
        Death death = new Death(getTimestamp() + randomD.getRandom(), newIndividual);
        pec.addEvent(death);
        newIndividual.setDeath(death); // ------------------------------

        Random_Exp randomR = new Random_Exp(newIndividual.calculateReproduce(population.ro));
        Reproduce reproduce = new Reproduce(getTimestamp() + randomR.getRandom(), newIndividual, death.getTimestamp());
        if (reproduce.compareTo(death) <= 0) {
            pec.addEvent(reproduce);
            newIndividual.setReproduce(reproduce); // ------------------------------
        }

        Random_Exp randomM = new Random_Exp(newIndividual.calculateMutate(population.sigma));
        Mutate mutate = new Mutate(getTimestamp() + randomM.getRandom(), newIndividual, death.getTimestamp());
        if (mutate.compareTo(death) <= 0) {
            pec.addEvent(mutate);
            newIndividual.setMutate(mutate); // ------------------------------
        }

        //System.out.println("Reproduce "+ this.individual);

    }

    // verify if it is post to death
}
