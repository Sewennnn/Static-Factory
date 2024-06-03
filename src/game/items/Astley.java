package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;
import game.monologues.Monologist;
import game.utilities.Utility;
import game.actions.MonologueAction;

import java.util.ArrayList;

/**
 * Class representing an Astley item.
 * Extends from the Item abstract class and implements the PrintableItem and Monologist interfaces.
 * Created by:
 * @author Tho Jun Quan
 *
 */
public class Astley extends Item implements PrintableItem, Monologist {
    private int turns;
    private static final int ERRORRATE = 0;
    private static final int CREDIT = 50;
    private static final int ITEM_REQ = 10;
    private static final int BALANCE_REQ = 50;
    private static final int HEALTH_REQ = 2;
    private boolean printSuccessful;
    private boolean subscribed;


    /**
     * Constructor to create an Astley item.
     * Astley item is a monologuist item that can be printed.
     * Astley item can be purchased by an actor.
     *
     * initialized subscribed flag to true, and turns to 0
     */
    public Astley() {
        super("Astley, an AI device", 'z', true);
        this.printSuccessful = true;
        this.turns = 0;
        this.subscribed = true;
    }

    /**
     * Gets the credit cost of the Astley item.
     * @return the credit cost of the item.
     */
    @Override
    public int getCredit() {
        return CREDIT;
    }

    /**
     * Gets the credit cost taken for purchasing the Astley item.
     * @return the credit cost taken for the item.
     */
    @Override
    public int creditTaken() {
        return CREDIT;
    }

    /**
     * Checks if the item can be printed successfully.
     * @return true
     */
    @Override
    public boolean getPrintSuccessful() {
        return this.printSuccessful;
    }

    /**
     * Prints a message indicating the subscription status.
     * @return
     */
    public boolean getSubscribed() {
        return subscribed;
    }

    /**
     * Sets the subscription status.
     * @param subscribed
     */
    public void setSubscribed(boolean subscribed) {
        this.subscribed = subscribed;
    }

    /**
     * Prints a message indicating the result of the item purchase.
     * If the owner has enough credits, the item is added to their inventory and deducts their balance.
     * If not, print and error message.
     * @param owner the owner trying to print Astley
     * @return
     */
    @Override
    public String print(Actor owner) {
        String msg;
        int creditTaken = creditTaken();

        if (getPrintSuccessful()) {
            if (owner.getBalance() >= creditTaken) {
                owner.deductBalance(creditTaken);
                owner.addItemToInventory(this);
                msg = owner.toString() + " successfully purchased " + this.toString() + " for " + String.valueOf(creditTaken) + " credits";
            } else {
                msg = owner.toString() + " does not have enough balance. Purchase failed.";
            }
        } else {
            owner.deductBalance(creditTaken);
            msg = String.valueOf(creditTaken) + " credits are taken from Intern, but " + owner.toString() + " doesn't receive anything in return!";
        }

        return msg;
    }

    /**
     * Every turn an actor holds the instance of Astley, turn increases by one.
     * When the turn is divisible by 5, the actor will be deducted 1 credit.
     * If the deduction is unable to happen due to insufficient balance, subscription fails, and it waits for the next 5 turns.
     * @param currentLocation The location of the actor carrying this Item.
     * @param actor The actor carrying this Item.
     */
    @Override
    public void tick(Location currentLocation, Actor actor) {
        turns++;
        if (turns % 5 == 0) {
            if (actor.getBalance() > 0) {
                actor.deductBalance(1);
                setSubscribed(true);
            } else {
                setSubscribed(false);
            }
        }
    }

    /**
     * Returns the allowable actions for the actor to perform on the Astley item.
     * If the actor has paid subscription fee, MonologueAction gets appended to the actionList
     * @param owner the actor that owns the item
     * @return ActionList of allowable actions
     */
    @Override
    public ActionList allowableActions(Actor owner) {
        ActionList actionList = new ActionList();
        if (getSubscribed()) {
            actionList.add(new MonologueAction(this));
        }
        return actionList;
    }

    /**
     * Creates a monologue for the actor to say.
     * Monologues are unlocked based on certain conditions, and the allowed options of the monologues are picked at random.
     * @param actor
     * @return a string representing the monologue
     */
    @Override
    public String createMonologue(Actor actor) {
        ArrayList<String> monologues = new ArrayList<>();
        monologues.add("The factory will never gonna give you up, valuable intern!");
        monologues.add("We promise we never gonna let you down with a range of staff benefits.");
        monologues.add("We never gonna run around and desert you, dear intern!");

        if(actor.getItemInventory().size() > ITEM_REQ){
            monologues.add("We never gonna make you cry with unfair compensation.");
        }

        if(actor.getBalance() > BALANCE_REQ){
            monologues.add("Trust is essential in this business. We promise we never gonna say goodbye to a valuable intern like you.");
        }

        if(actor.getAttribute(BaseActorAttributes.HEALTH) < HEALTH_REQ){
            monologues.add("Don't worry, we never gonna tell a lie and hurt you, unlike those hostile creatures.");
        }

        int random = Utility.generateRandomInt(0, monologues.size()-1);
        return monologues.get(random);
    }
}
