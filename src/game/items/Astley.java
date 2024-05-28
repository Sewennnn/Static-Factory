package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;

public class Astley extends Item implements PrintableItem{
    private int turns;
    private static final int ERRORRATE = 0;
    private static final int CREDIT = 50;
    private boolean printSuccessful;
    private boolean subscribed;

    /**
    * Constructor to create an Astley item.
    */
    public Astley(){
        super("Astley", 'z', true);
        this.printSuccessful = true;
        this.turns = 0;
        this.subscribed = true;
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
    @Override
    public void tick(Location currentLocation, Actor actor) {
        turns++;
        if (turns % 5 == 0) {
            if (actor.getBalance() > 0) {
                actor.deductBalance(1);
                subscribed = true;
            } else {
                subscribed = false;
            }
        }
    }
}
