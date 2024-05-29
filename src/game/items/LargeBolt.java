package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import game.Sellable;


/**
 * Class to create a large bolt item.
 * Created by:
 * @author
 */
public class LargeBolt extends Item implements Sellable {
    private final int PRICE = 25;

    /**
     * Constructor to create a large bolt item.
     */
    public LargeBolt(){
        super("bolt", '+', true);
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
