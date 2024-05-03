package game.grounds.normal_grounds;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;

/**
 * Class that creates a wall tile on the map.
 * Actors cannot walk through walls .
 * Created by:
 * @author Riordan D. Alfredo
 * Modified by:
 *
 */
public class Wall extends Ground {

    /**
     * Constructor.
     * Creates a wall tile with the '#' character.
     */
    public Wall() {
        super('#');
    }

    /**
     * Ensures that actors cannot walk through the wall.
     *
     * @param actor The actor trying to enter the tile.
     * @return False, indicating that actors cannot enter a wall tile.
     */
    @Override
    public boolean canActorEnter(Actor actor) {
        return false;
    }
}
