package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;

/**
 * The Teleportable interface should be implemented by any class whose instances are capable of teleporting within a game map.
 * @author Choong Yu Xin
 */
public interface Teleportable {

    /**
     * Generates a message indicating that the specified actor has arrived at the specified location due to teleportation.
     * @param actor the actor who has teleported.
     * @param location the location where the actor has arrived.
     * @return a message indicating the actor's arrival at the location.
     */
    String isTeleportable(Actor actor, Location location);

}
