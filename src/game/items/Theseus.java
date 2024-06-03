package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.positions.NumberRange;
import game.actions.TeleportAction;
import game.utilities.Utility;

/**
 * The Theseus class represents a teleportation item in the game.
 * It extends the Item class and implements PrintableItem and Teleportable interfaces.
 * Theseus allows the actor to teleport to a random location within the current map.
 * @author Choong Yu Xin
 */
public class Theseus extends Item implements PrintableItem, Teleportable{

    private static int CREDIT = 100;
    private boolean printSuccessful;

    /**
     * Constructs a Theseus item with a default name and display character.
     * Initializes the printSuccessful flag to true.
     */
    public Theseus(){
        super("THESEUS", '^', true);
        this.printSuccessful = true;
    }

    /**
     * Gets the credit cost of the Theseus item.
     * @return the credit cost of the item.
     */
    @Override
    public int getCredit() {
        return CREDIT;
    }

    /**
     * Gets the credit cost taken for purchasing the Theseus item.
     * @return the credit cost taken for the item.
     */
    @Override
    public int creditTaken() {
        return CREDIT;
    }

    /**
     * Checks if the item can be printed successfully.
     *
     * @return true if the item can be printed successfully, false otherwise.
     */
    @Override
    public boolean getPrintSuccessful() {
        return this.printSuccessful;
    }

    /**
     * Prints a message indicating the result of the item purchase.
     * If the owner has enough credits, the item is added to their inventory and their balance is deducted.
     * @param owner the actor attempting to purchase the item.
     * @return a message indicating the result of the purchase.
     */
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

    /**
     * Gets the list of allowable actions for the Theseus item at the specified location.
     * Adds a teleport action if the item is present at the location.
     * @param location the location to check for allowable actions.
     * @return an action list containing the allowable actions for the item.
     */
    @Override
    public ActionList allowableActions(Location location) {
        ActionList actionlist = new ActionList();

        if (location.getItems().contains(this)){
            NumberRange x_range = location.map().getXRange();
            NumberRange y_range = location.map().getYRange();
            int x_coordinate = Utility.generateRandomInt(x_range.min(), x_range.max());
            int y_coordinate = Utility.generateRandomInt(y_range.min(), y_range.max());

            actionlist.add(new TeleportAction(location.map().at(x_coordinate, y_coordinate), "current map", this));

        }
        return actionlist;


    }


    /**
     * Generates a message indicating the actor has arrived at a location after teleporting.
     * @param actor the actor who teleported.
     * @param location the location where the actor arrived.
     * @return a message indicating the actor's arrival at the location.
     */
    @Override
    public String isTeleportable(Actor actor, Location location) {
        String msg = actor.toString() + " arrived at " + location.toString() + " in current map" ;
        return msg;
    }
}
