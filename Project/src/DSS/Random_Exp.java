package DSS;

import java.util.Random;

/**
 * The Random_Exp class implements the Probability_Distribution interface {@link DSS.Probability_Distribution} to generate
 * random numbers according to an exponential distribution.
 */
public class Random_Exp implements Probability_Distribution {

    private final double m;
    private final Random random;

    /**
     * Constructs a Random_Exp object with the specified mean.
     *
     * @param m the mean of the exponential distribution
     */
    public Random_Exp(double m) {
        this.m = m;
        this.random = new Random();
    }

    /**
     * Generates a random number according to the exponential distribution with the
     * specified mean.
     *
     * @return a random number given by the exponential distribution of mean m
     */
    @Override
    public double getRandom() {
        double next = random.nextDouble();
        return -m * Math.log(1.0 - next);
    }
}
