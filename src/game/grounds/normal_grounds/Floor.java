package game.grounds.normal_grounds;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import game.Ability;
import game.Status;

/**
 * A class that represents the floor inside a building.
 * Created by:
 * @author Riordan D. Alfredo
 * Modified by:
 *
 */
public class Floor extends Ground {
    /**
     * Constructor for Floor class.
     * Creates a floor tile with the '_' character.
     */
    public Floor() {
        super('_');
    }

    /**
     * Determines if an actor can enter this floor tile.
     * Only player can freely enter and move on a floor tile.
     *
     * @param actor The actor attempting to enter the tile.
     * @return A boolean, depending if the actor is player(has Status HOSTILE_TO_ENEMY).
     */
    @Override
    public boolean canActorEnter(Actor actor) {
        return actor.hasCapability(Ability.ENTER_SPACESHIP);
    }
}
