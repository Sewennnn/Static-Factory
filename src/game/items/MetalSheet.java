package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.SellAction;
import game.Sellable;
import game.Utility;
import game.actions.ConsummableAction;

/**
 * Class representing a MetalSheet item.
 * Created by:
 * @author
 */
public class MetalSheet extends Item implements Sellable {
    private final int PRICE = 20;
    private static final int SPECIAL_EVENT = 60;
    private int balanceReceived;
    /**
     * Constructor to create a MetalSheet item.
     */
    public MetalSheet(){
        super("sheet", '%', true);
    }

    @Override
    public ActionList allowableActions(Actor owner, Location location) {
        ActionList actionList = new ActionList();
        actionList.add(new SellAction(this));
        return actionList;
    }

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
