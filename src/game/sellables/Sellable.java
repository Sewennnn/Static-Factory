package game.sellables;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

public interface Sellable {
    String sellItem(Actor owner, Actor buyer, GameMap gamemap);
}
