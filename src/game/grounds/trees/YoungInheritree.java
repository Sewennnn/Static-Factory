package game.grounds.trees;

import edu.monash.fit2099.engine.positions.Location;
import game.behaviours.DropFruitBehaviour;

/**
 * Class to create a young Inheritree.
 * The Inheritree can grow to mature and produce fruits.
 * Created by
 * @author Choong Yu Xin
 */
public class YoungInheritree implements TreeState {
    int youngInheritreeAge = 0;
    private static final int matureAge = 5;

    @Override
    public void tick(Location location, Tree tree){
        youngInheritreeAge++;
        if(youngInheritreeAge >= matureAge){
            tree.setTreeState(new OldInheritree());
        }
    }

    @Override
    public DropFruitBehaviour getDropFruitBehaviour(){
        return null;
    }

    @Override
    public char getDisplayChar() {
        return 'y';
    }
}