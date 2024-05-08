package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.weapons.WeaponItem;
import game.actions.AttackAction;

import static game.Utility.generateRandomInt;

public class DragonSlayerSword extends WeaponItem implements PrintableItem{

    private static final int ERRORRATE = 50;
    private static final int CREDIT = 100;
    private boolean printSuccessful;

    public DragonSlayerSword() {

        super("Dragon Slayer Sword", 'x', 50, "slashes", 75);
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
    public void print(Actor owner) {
        owner.addItemToInventory(new DragonSlayerSword());
    }


}
