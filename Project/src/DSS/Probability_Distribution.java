package DSS;

/**
 * The Probability_Distribution interface defines the structure for generating random numbers
 * according to a specific probability distribution.
 */
public interface Probability_Distribution {

    /**
     * Generates a random number according to the specific probability distribution
     * implemented by the class.
     *
     * @return a random number following the defined probability distribution
     */
    public double getRandom();
}
