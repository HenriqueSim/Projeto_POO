/**
 * Provides the classes and interfaces for managing operators for Evolutionary Programming.
 * 
 * <p>This package includes the following components:</p>
 * <ul>
 *   <li>{@link EP.Death Death} - Class representing a death event in the simulation. Extends the {@link DSS.Event Event} class.</li>
 *   <li>{@link EP.Mutate Mutate} - Class representing a mutation event in the simulation. Extends the {@link DSS.Event Event} class.</li>
 *   <li>{@link EP.Reproduce Reproduce} - Class representing a reproduction event in the simulation. Extends the {@link DSS.Event Event} class.</li>
 *   <li>{@link EP.Epidemic Epidemic} - Class responsible for simulating an epidemic by removing individuals based on their probability of survival.</li>
 *   <li>{@link EP.Individual Individual} - Class representing an individual in the population, with methods for setting and getting its attributes, as well as calculating death, reproduction, and mutation times.</li>
 *   <li>{@link EP.Population Population} - Class representing the population of individuals, including methods for managing individuals and calculating the best individual.</li>
 *   <li>{@link EP.Solution Solution} - Interface defining the structure for solutions, including methods for calculating comfort, mutating, reproducing, and getting a formatted representation of the solution.</li>
 * </ul>
 * 
 * <p>The package is designed to handle various operators affecting individuals in a population simulation,
 * ensuring the correct execution and management of these operators.</p>
 */
package EP;
