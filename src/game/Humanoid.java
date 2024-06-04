package game;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;
import game.sellables.Sellable;

import java.util.ArrayList;
import java.util.List;

/**
 * Class that represents the Humanoid Figure.
 * Extends the Enemy abstract class
 * Created by:
 * @author Tan Yu Jac
 */
public class Humanoid extends Actor {
    /**
     * The constructor of the Humanoid class.
     */
    public Humanoid() {
        super("Humanoid", 'H', 999);
        addCapability(Status.CAN_SELL_TO);
    }

    /**
     * Humanoid plays a turn by being stationary and doing nothing
     * @param actions    collection of possible Actions for this Actor
     * @param lastAction The Action this Actor took last turn. Can do interesting things in conjunction with Action.getNextAction()
     * @param map        the map containing the Actor
     * @param display    the I/O object to which messages may be written
     * @return a DoNothingAction where the Humanoid does nothing
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        return new DoNothingAction();
    }

}
