package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import game.actions.EmptyPotAction;

public class Gold extends Item {
    public Gold() {
        super("Pot of Gold", '$', true);
    }

    @Override
    public ActionList allowableActions(Actor owner){
        ActionList actionList = new ActionList();
        actionList.add(new EmptyPotAction(this));
        return actionList;
    }

}
