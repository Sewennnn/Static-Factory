package game.items.scraps;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import game.Utility;
import game.items.fruits.Edible;

public class pickles extends Edible {
    public pickles() {
        super("Pickles", 'n', true, 1);
    }

    @Override
    public String isConsummable(Actor owner) {
        // 50% chance of being expired
        boolean isExpired = Utility.generateRandomInt(0, 2) == 0;
        if (!isExpired){
            owner.removeItemFromInventory(this);
            owner.modifyAttribute(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, getHealRate());
            return "Player eats " + this + "and gains " + getHealRate() + " hp";
        } else {
            owner.removeItemFromInventory(this);
            owner.modifyAttribute(BaseActorAttributes.HEALTH, ActorAttributeOperations.DECREASE, getHealRate());
            return "Player eats " + this + "and loses " + getHealRate() + " hp";
        }
    }
}
