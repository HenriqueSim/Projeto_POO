/**
 * Provides the classes and interfaces for discrete event simulation.
 * 
 * <p>This package includes the following components:</p>
 * <ul>
 *   <li>{@link DSS.IEvent IEvent} - Interface defining the structure of events in the simulation.</li>
 *   <li>{@link DSS.Probability_Distribution Probability_Distribution} - Interface for generating random numbers according to a specific probability distribution.</li>
 *   <li>{@link DSS.Random_Exp Random_Exp} - Class implementing the Probability_Distribution interface to generate random numbers according to an exponential distribution.</li>
 *   <li>{@link DSS.Event Event} - Abstract class representing an event with a timestamp in the simulation.</li>
 *   <li>{@link DSS.Pec Pec} - Singleton class managing a priority queue of events, handling the execution of these events based on their timestamps.</li>
 * </ul>
 * 
 * <p>The package is designed to facilitate the creation and management of events in a discrete time event simulation, 
 * ensuring events are executed in the correct order based on their timestamps.</p>
 */
package DSS;