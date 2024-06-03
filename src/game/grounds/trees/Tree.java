package game.grounds.trees;

import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.utilities.Utility;


/**
 * Abstract class to create a tree on the map.
 * Created by:
 * @author Liong Kah Yee
 */
public abstract class Tree extends Ground {
    protected TreeState treeState;
    protected int age ;

    /**
     * Constructs a Tree with the specified initial state.
     *
     * @param initialState The initial state of the Tree.
     */
    public Tree(TreeState initialState) {
        super(initialState.getDisplayChar());
        this.treeState = initialState;
        this.age = 0;
    }

    /**
     * Sets the state of the tree to the new specified state.
     *
     * @param newTreeState The new state of the tree.
     */
    public void setTreeState(TreeState newTreeState){
        this.treeState = newTreeState;
    }

    /**
     * Increment the age of the tree and check if it's time to mature.
     * Drop fruits based on the dropFruitRate.
     *
     * @param location The location of the tree on the map.
     */
    public void tick(Location location){
        age++;
        treeState.tick(location, this);
    }

    /**
     * Returns the character representing the tree's state on the map.
     *
     * @return The character representing the tree's state.
     */
    public char getDisplayChar(){
        return treeState.getDisplayChar();
    }

}
