package DSS;

import java.util.Random;

public class Random_Exp implements Probability_Distribution{
	private final double m;
	private final Random random;
	
	//Constructor
	public Random_Exp(double m) {
		this.m = m;
		this.random = new Random();
	}
	
	
        @Override
	public double getRandom(){
		double next = random.nextDouble();
		return -m*Math.log(1.0-next);
	}
}
