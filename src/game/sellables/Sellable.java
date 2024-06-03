package game.sellables;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * Interface which provides a contract for items that are sellable to implement the sellItem method, allowing the
 * items to be sold
 *
 * Created by:
 * @author Tan Yu Jac
 */
public interface Sellable {
    /**
     * sellItem allows sellables to be sold
     * @param owner owner of the sellable item
     * @param buyer buyer of the sellable item
     * @param gamemap map that the actors are on
     * @return a string representing the sellable being sold
     */
    String sellItem(Actor owner, Actor buyer, GameMap gamemap);
}
