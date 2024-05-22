package DSS;

public abstract class Event implements Comparable<IEvent>{

    private double timestamp;
    private int parameter;
    private Population population;
    private Individual individual;

    public Event(Population population, Individual individual, int parameter){
        setParameter(parameter);
        setPopulation(population);
        setIndividual(individual);
        setTime();
    }

    public abstract void setTime();

    void setParameter(int parameter) {
        this.parameter = parameter;
    }

    void setPopulation(Population population) {
        this.population = population;
    }

    void setIndividual(Individual individual) {
        this.individual = individual;
    }

    int getParameter() {
        return this.parameter;
    }

    Population getPopulation() {
        return this.population;
    }

    Individual getIndividual() {
        return this.individual;
    }

    public double getTimestamp(){
        return this.timestamp;
    }


    @Override  // to be used in PriorityQueue
    public int compareTo(Event other) {
        return Integer.compare(getTimestamp(), other.getTimestamp());
    }
    
    public abstract void execute();
    
}
