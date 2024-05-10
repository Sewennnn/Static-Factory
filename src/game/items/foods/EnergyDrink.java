package game.items.foods;


import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.items.Item;
import game.actions.ConsummableAction;
import game.items.PrintableItem;
import game.items.foods.Consummable;


import static game.Utility.generateRandomInt;

public class EnergyDrink extends Item implements PrintableItem, Consummable {

    private static final int ERRORRATE = 20;
    private static final int CREDIT = 10;
    private boolean printSuccessful;

    private static final int HEALRATE = 1;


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
    public String print(Actor owner) {
        String msg = "";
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
        }

        return msg;

    }

    @Override
    public String isConsummable(Actor owner) {
        owner.removeItemFromInventory(this);
        owner.modifyAttribute(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, HEALRATE);
        return "Player drinks " + this.toString() + ". " + owner.toString() + " feels energised.";
    }
    @Override
    public ActionList allowableActions(Actor owner) {
        ActionList actionList = new ActionList();
        actionList.add(new ConsummableAction(this));
        return actionList;

    }
}
