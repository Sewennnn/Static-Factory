package game.items.foods;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.items.Item;
import game.actions.ConsummableAction;
import game.Utility;

import java.util.Random;

public class Pickles extends Item implements Consummable {
    private static final int HEALRATE = 1;
    public Pickles() {
        super("Jar of Pickles", 'n', true);
    }

    @Override
    public String isConsummable(Actor owner) {
        // 50% chance of being expired
        int isExpired = Utility.generateRandomInt(0, 101);
        if (isExpired < 50){
            owner.removeItemFromInventory(this);
            owner.modifyAttribute(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, HEALRATE);
            return "Player consumes " + this + " and gains " + HEALRATE + " hp";
        } else {
            owner.removeItemFromInventory(this);
            owner.modifyAttribute(BaseActorAttributes.HEALTH, ActorAttributeOperations.DECREASE, HEALRATE);
            return "Player consumes an expired " + this + ". " + owner + " feels sick.";
        }
    }
    @Override
    public ActionList allowableActions(Actor owner) {
        ActionList actionList = new ActionList();
        actionList.add(new ConsummableAction(this));
        return actionList;

    }
}
