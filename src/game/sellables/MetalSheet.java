package game.sellables;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.SellAction;
import game.sellables.Sellable;
import game.utilities.Utility;

import static game.Status.CAN_SELL_TO;


/**
 * Class representing a MetalSheet item.
 * Created by:
 * @author Liong Kah Yee
 * Modified by:
 * @author Tan Yu Jac
 */
public class MetalSheet extends Item implements Sellable {
    private static final int PRICE = 20;
    private static final int SPECIAL_EVENT = 60;
    private int balanceReceived;
    /**
     * Constructor to create a MetalSheet item.
     */
    public MetalSheet(){
        super("sheet", '%', true);
    }

    /**
     * ActionList of Actions that can be performed on the metal sheet
     * @param otherActor the actor that owns the item
     * @return ActionList of Actions that can be performed on the metal sheet
     */
    @Override
    public ActionList allowableActions(Actor otherActor, Location location) {
        ActionList actionList = new ActionList();
        if (otherActor.hasCapability(CAN_SELL_TO)){
            actionList.add(new SellAction(this));
        }
        return actionList;
    }

    /**
     * Allows the metal sheet to be sold. if the special event is triggered, the seller will only be paid half the price
     * of the metal pipe
     * @param owner actor selling the metal pipe
     * @param buyer actor buying the metal pipe
     * @param map map that both actors are on
     * @return a string representing the metal sheet being sold
     */
    @Override
    public String sellItem(Actor owner, Actor buyer, GameMap map) {
        owner.removeItemFromInventory(this);
        buyer.addItemToInventory(this);
        if (Utility.generateRandomInt(0,100) < SPECIAL_EVENT){
            balanceReceived = PRICE / 2;
        }else{
            balanceReceived = PRICE;
        }
        owner.addBalance(balanceReceived);
        return owner.toString() + " sells " + this + " for " + balanceReceived + " credits";
    }
}
