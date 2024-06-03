package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.sellables.Sellable;
import game.Status;

/**
 * SellAction class represents a sell action that allows sellables to be sold.
 * Created by
 * @author Tan Yu Jac
 */
public class SellAction extends Action {
    private Sellable sellable;

    /**
     * Constructor for SellAction class
     * @param sellable a sellable item
     */
    public SellAction(Sellable sellable){
        this.sellable = sellable;
    }

    /**
     * Executes the action of selling a sellable item to another actor
     * @param actor The actor performing the action.
     * @param map The map the actor is on.
     * @return a string representing the item being sold if the item can be sold, otherwise return null meaning item
     * cannot be sold
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        for (Exit exit: map.locationOf(actor).getExits()){
            Location surrounding = exit.getDestination();
            if (surrounding.containsAnActor()){
                Actor buyer = surrounding.getActor();
                if (buyer.hasCapability(Status.CAN_SELL_TO)){
                    return sellable.sellItem(actor, buyer, map);
                }
            }
        }
        return null;
    }

    /**
     * Provides a description of the action for displaying in the game menu.
     *
     * @param actor The actor performing the action.
     * @return A description of the action.
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor.toString() + " sells " + sellable;
    }
}
