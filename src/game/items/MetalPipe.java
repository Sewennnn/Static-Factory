package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.weapons.WeaponItem;
import game.Sellable;
import game.actions.AttackAction;

/**
 * Class representing a MetalPipe weapon item.
 * Created by:
 * @author
 */
public class MetalPipe extends WeaponItem implements Sellable {
    private final int PRICE = 35;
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
        return actionList;
    }

    @Override
    public String sellItem(Actor owner, Actor buyer) {
        owner.removeItemFromInventory(this);
        owner.addBalance(this.creditReceived());
        buyer.addItemToInventory(this);
        return owner.toString() + " sells " + this + " for " + PRICE + " credits";
    }

    @Override
    public int creditReceived() {
        return PRICE;
    }
}
