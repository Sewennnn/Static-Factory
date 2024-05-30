package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;

public class Theseus extends Item implements PrintableItem{

    private static int CREDIT = 100;
    private boolean printSuccessful;

    public Theseus(){
        super("THESEUS", '^', true);
        this.printSuccessful = true;
    }

    @Override
    public int getCredit() {
        return CREDIT;
    }

    @Override
    public int creditTaken() {
        return CREDIT;
    }

    @Override
    public boolean getPrintSuccessful() {
        return this.printSuccessful;
    }

    @Override
    public String print(Actor owner) {
        String msg = "";
        int creditTaken = creditTaken();

        if (getPrintSuccessful()) {
            if (owner.getBalance() >= creditTaken) {
                owner.deductBalance(creditTaken);
                owner.addItemToInventory(this);
                msg = owner.toString() + " successfully purchased " + this.toString() + " for " + String.valueOf(creditTaken) + " credits";
            } else {
                msg = owner.toString() + " does not have enough balance. Purchase failed.";
            }
        }

        return msg;

    }

}
