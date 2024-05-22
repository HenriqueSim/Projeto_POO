package Main;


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
        System.out.println("Hello World!");
    }

}
