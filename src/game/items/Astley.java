package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;

public class Astley extends Item implements PrintableItem{


    /**
    * Constructor to create an Astley item.
    */
    public Astley(){
        super("Astley", 'z', true);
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
