package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.monologues.Monologist;

/**
 * Class representing a MonologueAction. Extends from the Action abstract class.
 * Created by:
 * @author Tho Jun Quan

 */
public class MonologueAction extends Action {
    private Monologist monologist;

    /**
     * Constructor for MonologueAction
     * @param monologist the monologist that the actor listens to
     */
    public MonologueAction(Monologist monologist){
        this.monologist = monologist;
    }

    /**
     * Executes the action of listening to the monologist.
     * @param actor The actor performing the action.
     * @param map The map the actor is on.
     * @return A string message indicating the result of listening to the monologist.
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        return monologist + ": " + monologist.createMonologue(actor);
    }

    /**
     * Provides a description of the action for displaying in the game menu.
     * @param actor The actor performing the action.
     * @return A string describing the action.
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " listens to " + monologist;
    }
}
