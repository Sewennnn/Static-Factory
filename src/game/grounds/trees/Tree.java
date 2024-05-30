package game.grounds.trees;

import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;


/**
 * Abstract class to create a tree on the map.
 * Created by:
 * @author Choong Yu Xin
 */
public abstract class Tree extends Ground {
    protected TreeState treeState;
    protected int age ;

    public Tree(TreeState initialState) {
        super(initialState.getDisplayChar());
        this.treeState = initialState;
        this.age = 0;
    }

    public void setTreeState(TreeState newTreeState){
        this.treeState = newTreeState;
    }

    /**
     * Increment the age of the tree and check if it's time to mature(will mature at 5 tick).
     * Drop fruits based on the dropFruitRate.
     *
     * @param location The location of the tree on the map
     */

    public void tick(Location location){
        age++;
        treeState.tick(location, this);
    }

    public char getDisplayChar(){
        return treeState.getDisplayChar();
    }

}
