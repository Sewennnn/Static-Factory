package game.items.fruits;

import edu.monash.fit2099.engine.actors.Actor;

/**
 * Interface representing a consummable item.
 * Created by
 * @author
 */
public interface Consummable {


    /**
     * Performs the consumption action on the item.
     *
     * @param owner the actor consuming the item
     * @return a message indicating the consumption action
     */
    String isConsummable(Actor owner);


}
