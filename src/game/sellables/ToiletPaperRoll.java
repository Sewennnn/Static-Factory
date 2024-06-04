package game.sellables;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.SellAction;
import game.items.PrintableItem;
import game.sellables.Sellable;
import game.utilities.Utility;


import static game.Status.CAN_SELL_TO;
import static game.utilities.Utility.generateRandomInt;

/**
 * Class representing toilet paper rolls that an actor can print using a computer terminal and can also be consumed by
 * the actor
 * Created by:
 * @author Choong Yu Xin
 * Modified by:
 * @author Tan Yu Jac
 */
public class ToiletPaperRoll extends Item implements PrintableItem, Sellable {
    private static final int ERRORRATE = 75;
    private static int CREDIT = 5;
    private boolean printSuccessful;
    private static final int PRICE = 1;
    private static final int SPECIAL_EVENT = 50;
    private int balanceReceived;

    /**
     * Constructor for the toilet paper roll class
     */
    public ToiletPaperRoll() {
        super("Toilet Paper Roll", 's', true);
        this.printSuccessful = true;
    }

    /**
     * Getter to get the credit price of the toilet paper roll
     * @return
     */
    @Override
    public int getCredit() {
        return CREDIT;
    }

    /**
     * Returns the credit required by the computer terminal to print the toilet paper roll
     * @return integer representing the credit required by the computer terminal to print the toilet paper roll
     */
    @Override
    public int creditTaken() {
        if(ERRORRATE >= generateRandomInt(0, 100)){
            return 1;
        }
        return CREDIT;
    }

    /**
     * Getter to get whether the computer terminal can print the toilet paper roll
     * @return a boolean representing whether the computer terminal can print the toilet paper roll
     */
    @Override
    public boolean getPrintSuccessful() {
        return this.printSuccessful;
    }

    /**
     * Returns a message of whether the actor managed to pay credits to print the toilet paper roll
     * @param owner the owner owning the toilet paper roll
     * @return a string representing what happens when the actor attempts to print the toilet paper roll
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
     * ActionList of Actions that can be performed on the toilet paper roll
     * @param otherActor the actor that owns the item
     * @return ActionList of Actions that can be performed on the toilet paper roll
     */
    @Override
    public ActionList allowableActions(Actor otherActor, Location location) {
        ActionList actionList = new ActionList();
        if (otherActor.hasCapability(CAN_SELL_TO)){
            actionList.add(new SellAction(this));
        }
        return actionList;
    }

    /**
     * Allows the toilet paper roll to be sold. if the special event is triggered, the player owning the toilet paper
     * roll will be killed by the seller
     * @param owner actor selling the toilet paper roll
     * @param buyer actor buying the toiler paper roll
     * @param map map that both actors are on
     * @return a string representing the metal pipe being sold
     */
    @Override
    public String sellItem(Actor owner, Actor buyer, GameMap map) {
        if (Utility.generateRandomInt(0,100) < SPECIAL_EVENT){
            System.out.println(owner.toString() + " has met their demise at the hands of " + buyer.toString());
            return owner.unconscious(buyer, map);
        }else{
            owner.removeItemFromInventory(this);
            buyer.addItemToInventory(this);
            balanceReceived = PRICE;
            owner.addBalance(balanceReceived);
            return owner.toString() + " sells " + this + " for " + balanceReceived + " credits";
        }
    }
}
