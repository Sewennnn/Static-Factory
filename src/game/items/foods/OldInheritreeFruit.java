package game.items.foods;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.SellAction;
import game.sellables.Sellable;
import game.actions.ConsummableAction;

import static game.Status.CAN_SELL_TO;

/**
 * Class to create an old fruit from the YoungInheritree.
 * Created by:
 * @author Choong Yu Xin
 * Modified by:
 * @author Tan Yu Jac
 */
public class OldInheritreeFruit extends Item implements Consummable, Sellable {

    private final int HEALRATE = 2;
    private static final int PRICE = 30;

    private int balanceReceived;
    /**
     * Constructor to create an old Inheritree fruit.
     */
    public OldInheritreeFruit(){
        super("Old Inheritree Fruit", 'O', true);
    }

    /**
     * An actor can consume old inheritree fruits
     * @param owner the actor consuming the item
     * @return a string representing the action when an actor consumes big fruits
     */
    @Override
    public String isConsummable(Actor owner) {
        owner.removeItemFromInventory(this);
        owner.modifyAttribute(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, HEALRATE);
        return "Player eats " + this.toString() + "and gains " + HEALRATE + " hp";
    }

    /**
     * ActionList of Actions that can be performed on the old inheritree fruits
     * @param otherActor the actor that owns the item
     * @return ActionList of Actions that can be performed on the old inheritree fruits
     */
    @Override
    public ActionList allowableActions(Actor otherActor, Location location) {
        ActionList actionList = new ActionList();
        actionList.add(new ConsummableAction(this));
        if (otherActor.hasCapability(CAN_SELL_TO)){
            actionList.add(new SellAction(this));
        }
        return actionList;
    }

    /**
     * Allows the old inheritree fruit to be sold
     * @param owner owner of the old inheritree fruit
     * @param buyer buyer of the old inheritree fruit
     * @param map map that the actors are on
     * @return a string representing the old inheritree fruit being sold
     */
    @Override
    public String sellItem(Actor owner, Actor buyer, GameMap map){
        owner.removeItemFromInventory(this);
        buyer.addItemToInventory(this);
        balanceReceived = PRICE;
        owner.addBalance(balanceReceived);
        return owner.toString() + " sells " + this + " for " + balanceReceived + " credits";
    }
}
