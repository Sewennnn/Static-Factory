package game.items.foods;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.items.Item;
import game.actions.ConsummableAction;

/**
 * Class to create a young fruit from the YoungInheritree.
 * Created by:
 * @author
 */
public class YoungInheritreeFruit extends Item implements Consummable {
    private final int HEALRATE = 1;

    /**
     * Constructor to create a young Inheritree fruit.
     */
    public YoungInheritreeFruit() {
        super("Young Inheritree Fruit", 'o', true);
    }

    /**
     * An actor can consume young inheritree fruits
     * @param owner the actor consuming the item
     * @return a string representing the actor consuming the young inheritree fruits
     */
    @Override
    public String isConsummable(Actor owner) {
        owner.removeItemFromInventory(this);
        owner.modifyAttribute(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, HEALRATE);
        return "Player eats " + this.toString() + "and gains " + HEALRATE + " hp";
    }

    /**
     * ActionList of Actions that can be performed on the young inheritree fruits
     * @param owner the actor that owns the item
     * @return ActionList of Actions that can be performed on the young inheritree fruits
     */
    @Override
    public ActionList allowableActions(Actor owner) {
        ActionList actionList = new ActionList();
        actionList.add(new ConsummableAction(this));
        return actionList;

    }
}
