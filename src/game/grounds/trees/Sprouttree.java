package game.grounds.trees;

import edu.monash.fit2099.engine.positions.Location;

/**
 * Class representing the sprout state of a tree.
 * It can grow to Saplingtree but cannot produce any fruits.
 * Created by:
 * @author Liong Kah Yee
 */
public class Sprouttree implements TreeState{
    int sproutAge = 0;
    private static final int matureAge = 3;

    /**
     * Updates the state of the tree for the next tick. If the sprout age
     * reaches maturity, the tree transitions to the sapling state.
     *
     * @param location The location of the tree on the map.
     * @param tree The tree object whose state is being updated.
     */
    @Override
    public void tick(Location location, Tree tree) {
        sproutAge++;
        if (sproutAge >= matureAge) {
            tree.setTreeState(new Saplingtree());
        }
    }

    /**
     * Returns the character representing the sprout state on the map.
     *
     * @return The character representing the sprout state.
     */
    @Override
    public char getDisplayChar() {
        return ',';
    }
}
