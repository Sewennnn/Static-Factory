package game.grounds.trees;

import edu.monash.fit2099.engine.positions.Location;

/**
 * Class to create a young Inheritree.
 * It can grow to OldInheritree but cannot produce any fruits.
 * Created by
 * @author Liong Kah Yee
 */
public class YoungInheritree implements TreeState {
    int youngInheritreeAge = 0;
    private static final int matureAge = 5;

    /**
     * Updates the state of the tree for the next tick. If the young inheritree
     * age reaches maturity, the tree transitions to the old inheritree state.
     *
     * @param location The location of the tree on the map.
     * @param tree The tree object whose state is being updated.
     */
    @Override
    public void tick(Location location, Tree tree){
        youngInheritreeAge++;
        if(youngInheritreeAge >= matureAge){
            tree.setTreeState(new OldInheritree());
        }
    }

    /**
     * Returns the character representing the young inheritree state on the map.
     *
     * @return The character representing the young inheritree state.
     */
    @Override
    public char getDisplayChar() {
        return 'y';
    }
}