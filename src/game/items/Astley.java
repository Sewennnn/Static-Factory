package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;
import game.Monologist;
import game.Utility;
import game.actions.ConsummableAction;
import game.actions.MonologueAction;

import java.util.ArrayList;

public class Astley extends Item implements PrintableItem, Monologist {
    private int turns;
    private static final int ERRORRATE = 0;
    private static final int CREDIT = 50;
    private boolean printSuccessful;
    private boolean subscribed;


    /**
     * Constructor to create an Astley item.
     */
    public Astley() {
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

    public boolean getSubscribed() {
        return subscribed;
    }

    public void setSubscribed(boolean subscribed) {
        this.subscribed = subscribed;
    }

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

    @Override
    public ActionList allowableActions(Actor owner) {
        ActionList actionList = new ActionList();
        if (getSubscribed()) {
            actionList.add(new MonologueAction(this));
        }
        return actionList;
    }

    @Override
    public String createMonologue(Actor actor) {
        ArrayList<String> monologues = new ArrayList<>();
        monologues.add("The factory will never gonna give you up, valuable intern!");
        monologues.add("We promise we never gonna let you down with a range of staff benefits.");
        monologues.add("We never gonna run around and desert you, dear intern!");

        if(actor.getItemInventory().size() > 10){
            System.out.println(actor.getItemInventory().size());
            monologues.add("We never gonna make you cry with unfair compensation.");
        }

        if(actor.getBalance() > 50){
            System.out.println(actor.getBalance());
            monologues.add("Trust is essential in this business. We promise we never gonna say goodbye to a valuable intern like you.");
        }

        if(actor.getAttribute(BaseActorAttributes.HEALTH) < 2){
            System.out.println(actor.getAttribute(BaseActorAttributes.HEALTH));
            monologues.add("Don't worry, we never gonna tell a lie and hurt you, unlike those hostile creatures.");
        }

        int random = Utility.generateRandomInt(0, monologues.size()-1);
        return monologues.get(random);
    }
}
