package game.sellables;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.SellAction;
import game.sellables.Sellable;

import static game.Status.CAN_SELL_TO;


/**
 * Class to create a large bolt item.
 * Created by:
 * @author Liong Kah Yee
 * Modified by:
 * @author Tan Yu Jac
 */
public class LargeBolt extends Item implements Sellable {
    private static final int PRICE = 25;
    private int balanceReceived;

    /**
     * Constructor to create a large bolt item.
     */
    public LargeBolt(){
        super("bolt", '+', true);
    }

    /**
     * ActionList of Actions that can be performed on the large bolt
     * @param otherActor the actor that owns the item
     * @return ActionList of Actions that can be performed on the large bolt
     */
    @Override
    public ActionList allowableActions(Actor otherActor, Location location) {
        ActionList actionList = new ActionList();
        if (otherActor.hasCapability(CAN_SELL_TO)) {
            actionList.add(new SellAction(this));
        }
        return actionList;
    }

    /**
     * Allows the large bolt to be sold
     * @param owner actor selling the large bolt
     * @param buyer actor buying the large bolt
     * @param map map that the actors are on
     * @return a string representing the large bolt being sold
     */
    @Override
    public String sellItem(Actor owner, Actor buyer, GameMap map) {
        owner.removeItemFromInventory(this);
        buyer.addItemToInventory(this);
        balanceReceived = PRICE;
        owner.addBalance(balanceReceived);
        return owner.toString() + " sells " + this + " for " + balanceReceived + " credits";
    }
}
