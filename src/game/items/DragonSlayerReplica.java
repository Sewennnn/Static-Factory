package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.weapons.WeaponItem;
import game.actions.AttackAction;

import static game.utilities.Utility.generateRandomInt;

/**
 * Class representing a dragon slayer replica weapon
 * Extends from the WeaponItem abstract class and implements the PrintableItem interface
 * Created by:
 * @author Choong Yu Xin
 */
public class DragonSlayerReplica extends WeaponItem implements PrintableItem{

    private static final int ERRORRATE = 50;
    private static final int CREDIT = 100;
    private boolean printSuccessful;

    /**
     * Constructor for the dragon slayer replica class
     */
    public DragonSlayerReplica() {

        super("Dragon Slayer Replica", 'x', 50, "slashes", 75);
        this.printSuccessful = true;

    }

    /**
     * A dragon slayer replica can perform certain actions
     * @param otherActor the other actor
     * @param location the location of the other actor
     * @return ActionList of Actions that a dragon slayer replica can perform
     */
    @Override
    public ActionList allowableActions(Actor otherActor, Location location) {
        ActionList actionList = new ActionList();
        actionList.add(new AttackAction(otherActor, location.toString(), this));
        return actionList;
    }

    /**
     * Setter to set whether printing the dragon slayer replica is successful
     * @param printSuccessful a boolean representing whether printing the dragon slayer replica is successful
     */
    public void setPrintSuccessful(boolean printSuccessful) {
        this.printSuccessful = printSuccessful;
    }

    /**
     * Getter to get the base price of printing the dragon slayer replica
     * @return an integer representing the base price of printing the dragon slayer replica
     */
    @Override
    public int getCredit() {
        return CREDIT;
    }

    /**
     * The credits required by the computer terminal to print the dragon slayer replica
     * @return an integer representing the credits required by the computer terminal to print the dragon slayer replica
     */
    @Override
    public int creditTaken() {
        if (ERRORRATE >= generateRandomInt(0, 101)) {
            setPrintSuccessful(false);

        }
        return CREDIT;


    }

    /**
     * Getter to retrieve the boolean of whether the computer terminal can print the dragon slayer replica
     * @return a boolean representing whether the computer terminal can print the dragon slayer replica
     */
    @Override
    public boolean getPrintSuccessful() {
        return this.printSuccessful;
    }

    /**
     * What is displayed when an actor prints the dragon slayer item using the computer terminal
     * @param owner the owner trying to print a PrintableItem
     * @return a string displaying what happens when an actor prints the dragon slayer item using the computer terminal
     */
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
