package game.items.fruits;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.items.Item;
import game.actions.ConsummableAction;

/**
 * Abstract class to create a fruit item. This class implements Consummable interface.
 * Created by:
 * @author
 */
public abstract class Edible extends Item implements Consummable{

    private int healRate;

    public int getHealRate() {
        return healRate;
    }

    /***
     * Constructor for creating a fruit item.
     *  @param name the name of this Item
     * @param displayChar the character to use to represent this item if it is on the ground
     * @param portable true if and only if the Item can be picked up
     * @param healRate the amount of hit points the fruit restores when consumed
     */
    public Edible(String name, char displayChar, boolean portable, int healRate) {
        super(name, displayChar, portable);
        this.healRate = healRate;

    }

    /**
     * Consumes the fruit(executes the action), increasing the owner's health attribute.
     *
     * @param owner the actor consuming the fruit
     * @return a message indicating the consumption action
     */
    @Override
    public String isConsummable(Actor owner) {
        owner.removeItemFromInventory(this);
        owner.modifyAttribute(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, healRate);
        return "Player eats " + this.toString() + "and gains " + healRate + " hp";


    }

    /**
     * Generates the list of allowable actions for the owner of the fruit.
     * Allows the fruit to be consummed by the owner.
     * @param owner the actor owning the fruit
     * @return the list of allowable actions
     */
    @Override
    public ActionList allowableActions(Actor owner) {
        ActionList actionList = new ActionList();
        actionList.add(new ConsummableAction(this));
        return actionList;

    }


}
