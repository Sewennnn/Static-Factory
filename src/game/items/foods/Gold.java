package game.items.foods;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import game.actions.ConsummableAction;
import game.items.foods.Consummable;

public class Gold extends Item implements Consummable {
    public Gold() {
        super("Pot of Gold", '$', true);
    }

    @Override
    public String isConsummable(Actor owner) {
        owner.removeItemFromInventory(this);
        owner.addBalance(10);
        return owner + " empties out " + this + " and gains 10 credits. The rest are withheld as tax by the factory.";
    }

    @Override
    public ActionList allowableActions(Actor owner) {
        ActionList actionList = new ActionList();
        actionList.add(new ConsummableAction(this));
        return actionList;

    }

}
