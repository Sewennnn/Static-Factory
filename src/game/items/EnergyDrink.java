package game.items;


import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.items.Item;
import game.actions.ConsummableAction;
import game.items.foods.Consummable;
import game.items.foods.Edible;

import static game.Utility.generateRandomInt;

public class EnergyDrink extends Item implements PrintableItem, Consummable {

    private final int ERRORRATE = 20;
    private final int CREDIT = 10;
    private boolean printSuccessful;

    private final int HEALRATE = 1;


    public EnergyDrink() {
        super("Energy Drink", '*', true);
        this.printSuccessful = true;


    }

    @Override
    public int getCredit(){
        return CREDIT;
    }



    @Override
    public int creditTaken(){

        if (ERRORRATE >= generateRandomInt(0, 101)) {
            return (CREDIT * 2);

        }
        else return CREDIT;
    }

    @Override
    public boolean getPrintSuccessful() {
        return this.printSuccessful;
    }

    @Override
    public void print(Actor owner) {
        owner.addItemToInventory(new EnergyDrink());

    }

    @Override
    public String isConsummable(Actor owner) {
        owner.removeItemFromInventory(this);
        owner.modifyAttribute(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, HEALRATE);
        return "Player eats " + this.toString() + "and gains " + HEALRATE + " hp";
    }
    @Override
    public ActionList allowableActions(Actor owner) {
        ActionList actionList = new ActionList();
        actionList.add(new ConsummableAction(this));
        return actionList;

    }
}
