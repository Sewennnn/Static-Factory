package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.positions.NumberRange;
import game.actions.TeleportAction;
import game.utilities.Utility;

public class Theseus extends Item implements PrintableItem, Teleportable{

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


    @Override
    public String isTeleportable(Actor actor, Location location) {
        String msg = actor.toString() + " arrived at " + location.toString() + " in current map" ;
        return msg;
    }
}
