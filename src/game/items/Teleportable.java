package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;

public interface Teleportable {
    String isTeleportable(Actor actor, Location location);

}
