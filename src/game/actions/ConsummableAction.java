package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.items.foods.Consummable;

/**
 * ConsummableAction class represents a consume action on eatables.
 * Created by
 * @author Choong Yu Xin, Liong Kah Yee
 */
public class ConsummableAction extends Action {

    private Consummable consummable;


    /**
     * Constructor for ConsummableAction.
     *
     * @param consummable The consumable item to be consumed.
     */
    public ConsummableAction(Consummable consummable){
        this.consummable = consummable;
    }


    /**
     * Executes the action of consuming the consumable item by the actor.
     *
     * @param actor The actor performing the action.
     * @param map   The game map where the action is being executed.
     * @return A string message indicating the result of consuming the item.
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        String string_msg = consummable.isConsummable(actor);
        return string_msg;

    }

    /**
     * Provides a description of the action for displaying in the game menu.
     *
     * @param actor The actor performing the action.
     * @return A description of the action.
     */
    @Override
    public String menuDescription(Actor actor) {
        return "Player consumes " + consummable;
    }
}
