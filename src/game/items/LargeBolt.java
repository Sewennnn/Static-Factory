package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.Sellable;


/**
 * Class to create a large bolt item.
 * Created by:
 * @author
 */
public class LargeBolt extends Item implements Sellable {
    private final int PRICE = 25;
    private int balanceReceived;

    /**
     * Constructor to create a large bolt item.
     */
    public LargeBolt(){
        super("bolt", '+', true);
    }


    @Override
    public String sellItem(Actor owner, Actor buyer, GameMap map) {
        owner.removeItemFromInventory(this);
        buyer.addItemToInventory(this);
        balanceReceived = PRICE;
        owner.addBalance(balanceReceived);
        return owner.toString() + " sells " + this + " for " + balanceReceived + " credits";
    }
}
