package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;

public class Theseus extends Item implements PrintableItem{
    /***
     * Constructor.
     *  @param name the name of this Item
     * @param displayChar the character to use to represent this item if it is on the ground
     * @param portable true if and only if the Item can be picked up
     */
    public Theseus(String name, char displayChar, boolean portable) {
        super(name, displayChar, portable);
    }

    @Override
    public int getCredit() {
        return 0;
    }

    @Override
    public int creditTaken() {
        return 0;
    }

    @Override
    public boolean getPrintSuccessful() {
        return false;
    }

    @Override
    public String print(Actor owner) {
        return null;
    }
}
