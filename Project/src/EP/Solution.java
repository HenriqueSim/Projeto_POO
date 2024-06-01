package EP;

/**
 * Interface that represents a solution.
 * It is responsible for calculating the comfort of the solution, mutating the solution, reproducing the solution, and getting the formatted empire.
 * 
 * The interface has four methods, calculateComfort(), mutate(), reproSolution(), and getFormatedSolution().
 * 
 * Methods:
 * <ul>
 *   <li>{@link #calculateComfort()}: calculates the comfort of the solution</li>
 *   <li>{@link #mutate()}: mutates the solution</li>
 *   <li>{@link #reproSolution()}: reproduces the solution</li>
 *   <li>{@link #getFormatedSolution()}: gets the formatted solution</li>
 * </ul>
 */
public interface Solution {
    public double calculateComfort();
    public Solution mutate();
    public Solution reproSolution();
    public String getFormatedSolution();
    public Solution copySolution();
}
