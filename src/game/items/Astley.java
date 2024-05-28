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
        String msg;
        int creditTaken = creditTaken();

        if (getPrintSuccessful()){
            if(owner.getBalance() >= creditTaken){
                owner.deductBalance(creditTaken);
                owner.addItemToInventory(this);
                msg = owner.toString() + " successfully purchased " + this.toString() + " for " + String.valueOf(creditTaken) + " credits";
            }
            else{
                msg = owner.toString() + " does not have enough balance. Purchase failed.";
            }
        }else{
            owner.deductBalance(creditTaken);
            msg = String.valueOf(creditTaken) + " credits are taken from Intern, but " + owner.toString() + " doesn't receive anything in return!" ;
        }

        return msg;
    }

}
