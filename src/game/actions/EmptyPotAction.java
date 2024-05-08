package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;

public class EmptyPotAction extends Action {
    private Item item;
    public EmptyPotAction(Item item){
        this.item = item;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        actor.removeItemFromInventory(item);
        actor.addBalance(10);
        return actor + " empties out " + item.toString() + " and gains 10 credits. The rest are withheld as tax by the factory.";
    }

    /**
     * Provides a description of the action for displaying in the game menu.
     *
     * @param actor The actor performing the action.
     * @return A description of the action.
     */
    @Override
    public String menuDescription(Actor actor) {
        return "Player consumes " + item.toString();
    }


}
