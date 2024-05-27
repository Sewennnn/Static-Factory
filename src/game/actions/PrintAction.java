package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.items.PrintableItem;

/**
 * Class that represents a print action when an actor prints a PrintableItem using a computer terminal
 * Extends the Action abstract class
 */
public class PrintAction extends Action {

    private PrintableItem item;

    /**
     * Constructor for PrintAction
     * @param item the item to be printed by the actor
     */
    public PrintAction(PrintableItem item){
        this.item = item;
    }

    /**
     * Prints the PrintableItem
     * @param actor The actor performing the action.
     * @param map The map the actor is on.
     * @return a string representing the printing of the PrintableItem
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        return this.item.print(actor);
    }

    /**
     * Menu description when the actor pays credits to print a PrintableItem
     * @param actor The actor performing the action.
     * @return a string representing the time when an actor pays credits to print a PrintableItem
     */
    @Override
    public String menuDescription(Actor actor) {
        String msg = actor.toString() + " purchases " + item.toString()+ " for " + String.valueOf(item.getCredit()) + " credits";
        return msg;
    }
}
