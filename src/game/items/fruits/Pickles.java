package game.items.fruits;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;

import java.util.Random;

public class Pickles extends Edible {
    private static final Random random = new Random();
    public Pickles() {
        super("Jar of Pickles", 'n', true, 1);
    }

    @Override
    public String isConsummable(Actor owner) {
        // 50% chance of being expired
        boolean isExpired = random.nextDouble() < 0.5;
        if (!isExpired){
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
