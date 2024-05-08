package game.items.foods;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import game.Utility;

import java.util.Random;

public class Pickles extends Edible {
    private static final Random random = new Random();
    public Pickles() {
        super("Jar of Pickles", 'n', true, 1);
    }

    @Override
    public String isConsummable(Actor owner) {
        int isExpired = Utility.generateRandomInt(0, 101);
        // 50% chance of being expired
        if (isExpired < 50){
            owner.removeItemFromInventory(this);
            owner.modifyAttribute(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, getHealRate());
            return "Player consumes " + this + " and gains " + getHealRate() + " hp";
        } else {
            owner.removeItemFromInventory(this);
            owner.modifyAttribute(BaseActorAttributes.HEALTH, ActorAttributeOperations.DECREASE, getHealRate());
            return "Player consumes an expired " + this + ". " + owner + " feels sick.";
        }
    }
}
