package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;

public class Astley extends Item implements PrintableItem{
    private static final int ERRORRATE = 0;
    private static final int CREDIT = 50;
    private boolean printSuccessful;

    /**
    * Constructor to create an Astley item.
    */
    public Astley(){
        super("Astley", 'z', true);
        this.printSuccessful = true;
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
