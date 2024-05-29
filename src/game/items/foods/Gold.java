package game.items.foods;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.SellAction;
import game.Sellable;
import game.Utility;
import game.actions.ConsummableAction;
import game.items.foods.Consummable;

/**
 * Class representing a pot of gold that an actor can pick up and consume.
 * Extends the Item abstract class and implements the Consummable interface
 * Created by:
 * @author Liong Kah Yee
 */
public class Gold extends Item implements Consummable, Sellable {
    private final int PRICE = 500;
    private static final int SPECIAL_EVENT = 25;
    private int balanceReceived;
    /**
     * Constructor for the pot of gold
     */
    public Gold() {
        super("Pot of Gold", '$', true);
    }

    /**
     * What happens when an actor uses the pot of gold
     * @param owner the actor consuming the item
     * @return a string representing an actor using the pot of gold
     */
    @Override
    public String isConsummable(Actor owner) {
        owner.removeItemFromInventory(this);
        owner.addBalance(10);
        return owner + " empties out " + this + " and gains 10 credits. The rest are withheld as tax by the factory.";
    }

    /**
     * ActionList of actions that can be performed on the pot of gold
     * @param owner the actor that owns the item
     * @return an ActionList of actions that the pot of gold can perform
     */
    @Override
    public ActionList allowableActions(Actor owner) {
        ActionList actionList = new ActionList();
        actionList.add(new ConsummableAction(this));
        actionList.add(new SellAction(this));
        return actionList;

    }

    @Override
    public String sellItem(Actor owner, Actor buyer, GameMap map) {
        owner.removeItemFromInventory(this);
        buyer.addItemToInventory(this);
        if (Utility.generateRandomInt(0,100) < SPECIAL_EVENT){
            balanceReceived = PRICE - PRICE;
        }else{
            balanceReceived = PRICE;
        }
        owner.addBalance(balanceReceived);
        return owner.toString() + " sells " + this + " for " + balanceReceived + " credits";
    }
}
