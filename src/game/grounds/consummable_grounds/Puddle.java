package game.grounds.consummable_grounds;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.ConsummableAction;
import game.items.foods.Consummable;

/**
 * Class that represents a puddle on the map.
 * Created by:
 * @author Riordan D. Alfredo
 * Modified by:
 */


public class Puddle extends Ground implements Consummable {
    /**
     * Constructor for Puddle class.
     * Creates a puddle tile with the '~' character.
     */
    private int healRate = 1;
    private String name;

    /**
     * Constructor for the Puddle class
     */
    public Puddle() {
        super('~');
        this.name = "A random puddle of water";
    }

    /**
     * An actor can consume from the Puddle
     * @param actor the actor consuming the item
     * @return a string representing the situation when an actor drinks from the puddle
     */
    @Override
    public String isConsummable(Actor actor) {
        actor.modifyAttributeMaximum(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, healRate);
        return "Player drinks from " + name + ".." + actor + " feels invigorated.";
    }

    /**
     * Generates the list of allowable actions for the owner of the fruit.
     * Allows the puddle of water to be consummed by the owner.
     * @param actor the actor owning the fruit
     * @return the list of allowable actions
     */
    @Override
    public ActionList allowableActions(Actor actor, Location location, String direction) {
        ActionList actionList = new ActionList();
        if (location.containsAnActor()){
            actionList.add(new ConsummableAction(this));
        }
        return actionList;
    }

    @Override
    public String toString() {
        return name;
    }
}
