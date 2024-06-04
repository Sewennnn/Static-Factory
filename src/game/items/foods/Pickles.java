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
import game.utilities.Utility;

import static game.Status.CAN_SELL_TO;

/**
 * Class that represents a jar of pickles that can be picked up by an item and consumed by the actor
 * Created by:
 * @author Choong Yu Xin
 * Modified by:
 * @author Tan Yu Jac
 */
public class Pickles extends Item implements Consummable, Sellable {
    private static final int HEALRATE = 1;
    private static final int PRICE = 25;
    private static final int SPECIAL_EVENT = 50;
    private int balanceReceived;

    /**
     * Constructor for the pickles class
     */
    public Pickles() {
        super("Jar of Pickles", 'n', true);
    }

    /**
     * An actor can consume a jar of pickles
     * @param owner the actor consuming the item
     * @return a string representing the situation when the actor consumes a jar of pickles
     */
    @Override
    public String isConsummable(Actor owner) {
        // 50% chance of being expired
        int isExpired = Utility.generateRandomInt(0, 100);
        if (isExpired < 50){
            owner.removeItemFromInventory(this);
            owner.modifyAttribute(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, HEALRATE);
            return "Player consumes " + this + " and gains " + HEALRATE + " hp";
        } else {
            owner.removeItemFromInventory(this);
            owner.modifyAttribute(BaseActorAttributes.HEALTH, ActorAttributeOperations.DECREASE, HEALRATE);
            return "Player consumes an expired " + this + ". " + owner + " feels sick.";
        }
    }

    /**
     * ActionList of Actions that can be performed on the jar of pickles
     * @param otherActor the actor that owns the item
     * @return ActionList of Actions that can be performed on the jar of pickles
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
     * Allows the jar of pickles to be sold. if the special event is triggered, the player will be paid double the price
     * of the jar of pickles
     * @param owner actor selling the jar of pickles
     * @param buyer actor buying the jar of pickles
     * @param map map that the actors are on
     * @return a string representing the jar of pickles being sold
     */
    @Override
    public String sellItem(Actor owner, Actor buyer, GameMap map) {
        owner.removeItemFromInventory(this);
        buyer.addItemToInventory(this);
        if (Utility.generateRandomInt(0,100) < SPECIAL_EVENT){
            balanceReceived = PRICE * 2;
        }else{
            balanceReceived = PRICE;
        }
        owner.addBalance(balanceReceived);
        return owner.toString() + " sells " + this + " for " + balanceReceived + " credits";
    }
}
