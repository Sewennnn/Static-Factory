package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.weapons.WeaponItem;
import game.actions.AttackAction;

import static game.Utility.generateRandomInt;

public class DragonSlayerReplica extends WeaponItem implements PrintableItem{

    private static final int ERRORRATE = 50;
    private static final int CREDIT = 100;
    private boolean printSuccessful;

    public DragonSlayerReplica() {

        super("Dragon Slayer Replica", 'x', 50, "slashes", 75);
        this.printSuccessful = true;

    }

    @Override
    public ActionList allowableActions(Actor otherActor, Location location) {
        ActionList actionList = new ActionList();
        actionList.add(new AttackAction(otherActor, location.toString(), this));
        return actionList;
    }

    public void setPrintSuccessful(boolean printSuccessful) {
        this.printSuccessful = printSuccessful;
    }

    @Override
    public int getCredit() {
        return CREDIT;
    }

    @Override
    public int creditTaken() {
        if (ERRORRATE >= generateRandomInt(0, 101)) {
            setPrintSuccessful(false);

        }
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
