package game.grounds.trees;

import edu.monash.fit2099.engine.positions.Location;

/**
 * Interface representing the state of a tree object.
 * Created by:
 * @author Liong Kah Yee
 */
public interface TreeState {
    /**
     * Updates the state of the tree for the next tick.
     *
     * @param location The location of the tree on the map.
     * @param tree The tree object whose state is being updated.
     */
    void tick(Location location, Tree tree);

    /**
     * Returns the character representing the tree's state on the map.
     *
     * @return The character representing the tree's state.
     */
    char getDisplayChar();
}
