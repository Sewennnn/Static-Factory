package game.monologues;

import edu.monash.fit2099.engine.actors.Actor;

/**
 * An interface that allows classes that implement it to create a monologue.
 * Created by:
 * @author Tho Jun Quan
 *
 */
public interface Monologist {
    /**
     * Method to be implemented to create a monologue.
     * @param actor
     * @return a string representing the monologue
     */
    String createMonologue(Actor actor);
}
