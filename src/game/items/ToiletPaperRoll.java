package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;

import static game.Utility.generateRandomInt;

public class ToiletPaperRoll extends Item implements PrintableItem{
    private static final int ERRORRATE = 75;
    private int CREDIT = 5;
    private boolean printSuccessful;

    public ToiletPaperRoll() {
        super("Toilet Paper Roll", 's', true);
        this.printSuccessful = true;
    }

    @Override
    public int getCredit() {
        return CREDIT;
    }



    @Override
    public int creditTaken() {
        if(ERRORRATE >= generateRandomInt(0, 101)){
            return 1;


        }
        return CREDIT;
    }

    @Override
    public boolean getPrintSuccessful() {
        return this.printSuccessful;
    }

    @Override
    public void print(Actor owner) {
        owner.addItemToInventory(new ToiletPaperRoll());
    }
}
