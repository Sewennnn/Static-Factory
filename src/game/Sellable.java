package game;

import edu.monash.fit2099.engine.actors.Actor;

public interface Sellable {
    String sellItem(Actor owner, Actor buyer);

    int creditReceived();
}
