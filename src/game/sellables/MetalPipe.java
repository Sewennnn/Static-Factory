package game.sellables;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.weapons.WeaponItem;
import game.actions.SellAction;
import game.sellables.Sellable;
import game.actions.AttackAction;

import static game.Status.CAN_SELL_TO;

/**
 * Class representing a MetalPipe weapon item.
 * Created by:
 * @author Liong Kah Yee
 * Modified by:
 * @author Tan Yu Jac
 */
public class MetalPipe extends WeaponItem implements Sellable {
    private static final int PRICE = 35;
    private int balanceReceived;
    /**
     * Constructor to create a MetalPipe weapon item.
     *
     */
    public MetalPipe() {
        super("metal pipe", '!', 1, "bonks", 20);
    }

    /**
     * Returns a list of allowable actions for the MetalPipe item.
     * MetalPipe can be used to attack other actors.
     * @param otherActor The other actor involved in the action.
     * @param location   The location where the action takes place.
     * @return A list of allowable actions.
     */
    @Override
    public ActionList allowableActions(Actor otherActor, Location location) {
        ActionList actionList = new ActionList();
        actionList.add(new AttackAction(otherActor, location.toString(), this));
        if (otherActor.hasCapability(CAN_SELL_TO)){
            actionList.add(new SellAction(this));
        }
        return actionList;
    }

    /**
     * Allows the metal pipe to be sold.
     * @param owner actor selling the metal pipe
     * @param buyer actor buying the metal pipe
     * @param map map where both actors are on
     * @return a string representing the metal pipe being sold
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
