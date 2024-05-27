package game.items;

import edu.monash.fit2099.engine.actors.Actor;

/**
 * An interface that allows the computer terminal to print items
 * Created by:
 * @author Choong Yu Xin
 */
public interface PrintableItem {

    /**
     * Method to be implemented to get the base price for printing a PrintableItem
     * @return an integer representing the base price for printing a PrintableItem
     */
    int getCredit();

    /**
     * Method to be implemented to get the credits required by the computer terminal to print a PrintableItem
     * @return an integer representing the credits required by the computer terminal to print a PrintableItem
     */
    int creditTaken();

    /**
     * Method to be implemented to get a boolean of whether the computer terminal can print the PrintableItem
     * @return a boolean of whether the computer terminal can print the PrintableItem
     */
    boolean getPrintSuccessful();

    /**
     * Method to be implemented representing the action when an actor prints a PrintableItem using the computer terminal
     * @param owner the owner trying to print a PrintableItem
     * @return a string of the actor printing the PrintableItem
     */
    String print(Actor owner);
}
