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

/**
 * Class representing an energy drink that an actor can print using a computer terminal and can also be consumed by the
 * actor
 * Extends the Item abstract class and implements the Printable Item and Consummable interfaces
 * Created by:
 * @author Choong Yu Xin
 */
public class EnergyDrink extends Item implements PrintableItem, Consummable {

    private static final int ERRORRATE = 20;
    private static final int CREDIT = 10;
    private boolean printSuccessful;

    private static final int HEALRATE = 1;

    /**
     * Constructor for the energy drink class
     */
    public EnergyDrink() {
        super("Energy Drink", '*', true);
        this.printSuccessful = true;


    }

    /**
     * Getter to get the base price of printing the energy drink
     * @return an integer representing the base price of printing the energy drink
     */
    @Override
    public int getCredit(){
        return CREDIT;
    }


    /**
     * The credits required by the computer terminal to print the energy drink
     * @return an integer representing the credits required by the computer terminal to print the energy drink
     */
    @Override
    public int creditTaken(){

        if (ERRORRATE >= generateRandomInt(0, 101)) {
            return (CREDIT * 2);

        }
        else return CREDIT;
    }

    /**
     * Getter to retrieve the boolean of whether the computer terminal can print the energy drink
     * @return a boolean representing whether the computer terminal can print the energy drink
     */
    @Override
    public boolean getPrintSuccessful() {
        return this.printSuccessful;
    }

    /**
     * What is displayed when an actor prints the energy drink item using the computer terminal
     * @param owner the owner trying to print a PrintableItem
     * @return a string displaying what happens when an actor prints the energy drink item using the computer terminal
     */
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

    /**
     * An actor can consume the energy drink
     * @param owner the actor consuming the item
     * @return a string representing the actor consuming the energy drink
     */
    @Override
    public String isConsummable(Actor owner) {
        owner.removeItemFromInventory(this);
        owner.modifyAttribute(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, HEALRATE);
        return "Player drinks " + this.toString() + ". " + owner.toString() + " feels energised.";
    }

    /**
     * ActionList of Actions that can be performed on the energy drink
     * @param owner the actor that owns the item
     * @return ActionList of Actions that can be performed on the energy drink
     */
    @Override
    public ActionList allowableActions(Actor owner) {
        ActionList actionList = new ActionList();
        actionList.add(new ConsummableAction(this));
        return actionList;

    }
}
