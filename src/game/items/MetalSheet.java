package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import game.Sellable;
import game.Utility;

/**
 * Class representing a MetalSheet item.
 * Created by:
 * @author
 */
public class MetalSheet extends Item implements Sellable {
    private final int PRICE = 20;
    private static final int SPECIAL_EVENT = 60;
    /**
     * Constructor to create a MetalSheet item.
     */
    public MetalSheet(){
        super("sheet", '%', true);
    }

    @Override
    public String sellItem(Actor owner, Actor buyer) {
        owner.removeItemFromInventory(this);
        buyer.addItemToInventory(this);
        int balanceReceived = creditReceived();
        owner.addBalance(balanceReceived);
        return owner.toString() + " sells " + this + " for " + balanceReceived + " credits";
    }

    @Override
    public int creditReceived() {
        if (Utility.generateRandomInt(0,100) < SPECIAL_EVENT){
            return PRICE / 2;
        }else{
            return PRICE;
        }
    }
}
