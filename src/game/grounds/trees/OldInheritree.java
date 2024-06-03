package game.grounds.trees;

import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;
import game.behaviours.DropFruitBehaviour;
import game.items.foods.OldInheritreeFruit;

/**
 * Class representing the mature state of a tree.
 * It will produce fruits but can't grow into any stage anymore.
 * Created by:
 * @author Liong Kah Yee
 */

public class OldInheritree implements TreeState {
    private final Item fruit = new OldInheritreeFruit();
    private final int dropFruitRate = 20;
    private final DropFruitBehaviour dropFruitBehaviour = new DropFruitBehaviour();

    /**
     * Updates the state of the tree for the next tick by triggering the drop
     * fruit behavior.
     *
     * @param location The location of the tree on the map.
     * @param tree The tree object whose state is being updated.
     */
    @Override
    public void tick(Location location, Tree tree){
        dropFruitBehaviour.dropFruit(location, fruit, dropFruitRate);
    }

    /**
     * Returns the character representing the old inheritree state on the map.
     *
     * @return The character representing the old inheritree state.
     */
    @Override
    public char getDisplayChar() {
        return 'T';
    }
}
