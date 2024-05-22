package DSS;

import java.util.Random;

public class Random_Exp implements Probability_Distribution{
	private double m;
	private Random random;
	
	//Constructor
	public Random_Exp(double m) {
		this.m = m;
		this.random = new Random();
	}
	
	@Override
	public static double getRandom():
		double next = random.nextDouble();
		return -m*Math.log(1.0-next);
}
